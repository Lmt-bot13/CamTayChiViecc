package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlaylistAddCheck
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.data.TaskEntity
import com.example.ui.components.AboutDialog
import com.example.ui.components.TaskCard
import com.example.ui.theme.DarkHeaderGradientEnd
import com.example.ui.theme.DarkHeaderGradientMid
import com.example.ui.theme.DarkHeaderGradientStart
import com.example.ui.theme.HeaderGradientEnd
import com.example.ui.theme.HeaderGradientMid
import com.example.ui.theme.HeaderGradientStart
import com.example.ui.theme.SoViecTheme

@Composable
fun SoViecRoute(viewModel: TaskViewModel) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val snackbarHostState = remember { SnackbarHostState() }
  val context = LocalContext.current

  LaunchedEffect(viewModel) {
    viewModel.events.collect { event ->
      when (event) {
        is TaskEvent.TaskAdded -> {
          snackbarHostState.currentSnackbarData?.dismiss()
          snackbarHostState.showSnackbar(
            message = context.getString(R.string.snackbar_task_added),
            duration = SnackbarDuration.Short,
          )
        }
        is TaskEvent.TaskDeleted -> {
          snackbarHostState.currentSnackbarData?.dismiss()
          val previewTitle =
            if (event.task.title.length > 26) {
              event.task.title.take(26) + "…"
            } else {
              event.task.title
            }
          val result =
            snackbarHostState.showSnackbar(
              message = context.getString(R.string.snackbar_task_deleted, previewTitle),
              actionLabel = context.getString(R.string.action_undo),
              duration = SnackbarDuration.Short,
            )
          if (result == SnackbarResult.ActionPerformed) {
            viewModel.onUndoDelete(event.task)
          }
        }
      }
    }
  }

  SoViecScreen(
    uiState = uiState,
    snackbarHostState = snackbarHostState,
    onInputChanged = viewModel::onInputChanged,
    onClearInput = viewModel::onClearInput,
    onAddTask = viewModel::onAddTask,
    onFilterSelected = viewModel::onFilterSelected,
    onToggleTask = viewModel::onToggleTask,
    onDeleteTask = viewModel::onDeleteTask,
  )
}

@Composable
fun SoViecScreen(
  uiState: TaskUiState,
  snackbarHostState: SnackbarHostState,
  onInputChanged: (String) -> Unit,
  onClearInput: () -> Unit,
  onAddTask: () -> Unit,
  onFilterSelected: (TaskFilter) -> Unit,
  onToggleTask: (TaskEntity) -> Unit,
  onDeleteTask: (TaskEntity) -> Unit,
) {
  val focusManager = LocalFocusManager.current
  var showAboutDialog by rememberSaveable { mutableStateOf(false) }

  if (showAboutDialog) {
    AboutDialog(onDismiss = { showAboutDialog = false })
  }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    snackbarHost = {
      SnackbarHost(
        hostState = snackbarHostState,
        modifier = Modifier.navigationBarsPadding().imePadding().padding(bottom = 8.dp),
      )
    },
  ) { _ ->
    Column(modifier = Modifier.fillMaxSize()) {
      SoViecHeader(
        totalCount = uiState.totalCount,
        activeCount = uiState.activeCount,
        completedCount = uiState.completedCount,
        onInfoClick = { showAboutDialog = true },
      )

      Column(
        modifier =
          Modifier.fillMaxWidth()
            .weight(1f)
            .widthIn(max = 640.dp)
            .align(Alignment.CenterHorizontally)
            .navigationBarsPadding()
            .imePadding()
      ) {
        AddTaskSection(
          inputText = uiState.inputText,
          showEmptyError = uiState.showEmptyInputError,
          onInputChanged = onInputChanged,
          onClearInput = onClearInput,
          onAddTask = {
            if (uiState.inputText.isNotBlank()) {
              focusManager.clearFocus()
            }
            onAddTask()
          },
          modifier = Modifier.padding(horizontal = 16.dp).padding(top = 16.dp),
        )

        FilterChipsRow(
          selectedFilter = uiState.filter,
          totalCount = uiState.totalCount,
          activeCount = uiState.activeCount,
          completedCount = uiState.completedCount,
          onFilterSelected = onFilterSelected,
          modifier = Modifier.padding(top = 12.dp, bottom = 8.dp),
        )

        if (!uiState.isLoading && uiState.filteredTasks.isEmpty()) {
          EmptyTasksState(
            filter = uiState.filter,
            modifier = Modifier.fillMaxWidth().weight(1f).padding(horizontal = 24.dp),
          )
        } else {
          LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f).testTag("task_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            items(
              items = uiState.filteredTasks,
              key = { it.id },
            ) { task ->
              TaskCard(
                task = task,
                onToggle = { onToggleTask(task) },
                onDelete = { onDeleteTask(task) },
                modifier = Modifier.animateItem(),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun SoViecHeader(
  totalCount: Int,
  activeCount: Int,
  completedCount: Int,
  onInfoClick: () -> Unit,
) {
  val isDark = isSystemInDarkTheme()
  val gradientBrush =
    remember(isDark) {
      val colors =
        if (isDark) {
          listOf(DarkHeaderGradientStart, DarkHeaderGradientMid, DarkHeaderGradientEnd)
        } else {
          listOf(HeaderGradientStart, HeaderGradientMid, HeaderGradientEnd)
        }
      Brush.linearGradient(colors = colors)
    }

  val formattedDate = remember { DateFormatter.formatHeaderDate() }
  val progressTarget = if (totalCount == 0) 0f else completedCount.toFloat() / totalCount.toFloat()
  val animatedProgress by
    animateFloatAsState(
      targetValue = progressTarget,
      animationSpec = tween(durationMillis = 320),
      label = "header_progress",
    )

  val statusSubtitle =
    when {
      totalCount == 0 -> stringResource(R.string.header_subtitle_empty)
      activeCount == 0 -> stringResource(R.string.header_subtitle_all_done)
      else -> stringResource(R.string.header_remaining_format, activeCount)
    }

  Surface(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp),
    color = Color.Transparent,
    shadowElevation = 4.dp,
  ) {
    Box(modifier = Modifier.fillMaxWidth().background(gradientBrush)) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 640.dp)
            .align(Alignment.Center)
            .statusBarsPadding()
            .padding(start = 20.dp, end = 12.dp, top = 14.dp, bottom = 20.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Box(
              modifier =
                Modifier.size(42.dp).background(Color.White.copy(alpha = 0.18f), RoundedCornerShape(12.dp)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.PlaylistAddCheck,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(26.dp),
              )
            }
            Column {
              Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
              )
              Text(
                text = formattedDate,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.85f),
              )
            }
          }

          IconButton(
            onClick = onInfoClick,
            modifier = Modifier.testTag("info_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Info,
              contentDescription = stringResource(R.string.action_info_cd),
              tint = Color.White,
              modifier = Modifier.size(24.dp),
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
          shape = RoundedCornerShape(16.dp),
          color = Color.White.copy(alpha = 0.16f),
          border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
          modifier = Modifier.fillMaxWidth().padding(end = 8.dp),
        ) {
          Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector =
                    if (totalCount > 0 && activeCount == 0) {
                      Icons.Rounded.CheckCircle
                    } else {
                      Icons.Rounded.TaskAlt
                    },
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = statusSubtitle,
                  style = MaterialTheme.typography.labelLarge,
                  color = Color.White,
                  modifier = Modifier.testTag("remaining_count_label"),
                )
              }

              if (totalCount > 0) {
                Text(
                  text = stringResource(R.string.header_progress_format, completedCount, totalCount),
                  style = MaterialTheme.typography.labelMedium,
                  color = Color.White.copy(alpha = 0.9f),
                )
              }
            }

            if (totalCount > 0) {
              LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape),
                color = Color(0xFF7DD3FC),
                trackColor = Color.White.copy(alpha = 0.22f),
                strokeCap = StrokeCap.Round,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun AddTaskSection(
  inputText: String,
  showEmptyError: Boolean,
  onInputChanged: (String) -> Unit,
  onClearInput: () -> Unit,
  onAddTask: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.Top,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      OutlinedTextField(
        value = inputText,
        onValueChange = onInputChanged,
        modifier = Modifier.weight(1f).testTag("task_input_field"),
        placeholder = {
          Text(
            text = stringResource(R.string.input_placeholder),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
          )
        },
        singleLine = true,
        isError = showEmptyError,
        shape = RoundedCornerShape(14.dp),
        colors =
          OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            errorContainerColor = MaterialTheme.colorScheme.surface,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
          ),
        trailingIcon = {
          AnimatedVisibility(
            visible = inputText.isNotEmpty(),
            enter = fadeIn(),
            exit = fadeOut(),
          ) {
            IconButton(
              onClick = onClearInput,
              modifier = Modifier.testTag("clear_input_button"),
            ) {
              Icon(
                imageVector = Icons.Rounded.Close,
                contentDescription = stringResource(R.string.action_clear_input_cd),
                modifier = Modifier.size(20.dp),
              )
            }
          }
        },
        keyboardOptions =
          KeyboardOptions(
            capitalization = KeyboardCapitalization.Sentences,
            imeAction = ImeAction.Done,
          ),
        keyboardActions = KeyboardActions(onDone = { onAddTask() }),
      )

      Button(
        onClick = onAddTask,
        shape = RoundedCornerShape(14.dp),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.height(56.dp).testTag("add_task_button"),
      ) {
        Icon(
          imageVector = Icons.Rounded.Add,
          contentDescription = null,
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = stringResource(R.string.action_add),
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
          maxLines = 1,
        )
      }
    }

    AnimatedVisibility(visible = showEmptyError) {
      Text(
        text = stringResource(R.string.input_error_empty),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.padding(start = 14.dp, top = 6.dp).testTag("input_error_text"),
      )
    }
  }
}

@Composable
private fun FilterChipsRow(
  selectedFilter: TaskFilter,
  totalCount: Int,
  activeCount: Int,
  completedCount: Int,
  onFilterSelected: (TaskFilter) -> Unit,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .horizontalScroll(rememberScrollState())
        .padding(horizontal = 16.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    SoViecFilterChip(
      label = "${stringResource(R.string.filter_all)} ($totalCount)",
      selected = selectedFilter == TaskFilter.ALL,
      onClick = { onFilterSelected(TaskFilter.ALL) },
      testTag = "filter_chip_all",
    )
    SoViecFilterChip(
      label = "${stringResource(R.string.filter_active)} ($activeCount)",
      selected = selectedFilter == TaskFilter.ACTIVE,
      onClick = { onFilterSelected(TaskFilter.ACTIVE) },
      testTag = "filter_chip_active",
    )
    SoViecFilterChip(
      label = "${stringResource(R.string.filter_completed)} ($completedCount)",
      selected = selectedFilter == TaskFilter.COMPLETED,
      onClick = { onFilterSelected(TaskFilter.COMPLETED) },
      testTag = "filter_chip_completed",
    )
  }
}

@Composable
private fun SoViecFilterChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  FilterChip(
    selected = selected,
    onClick = onClick,
    label = {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        maxLines = 1,
      )
    },
    shape = RoundedCornerShape(12.dp),
    colors =
      FilterChipDefaults.filterChipColors(
        containerColor = MaterialTheme.colorScheme.surface,
        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
      ),
    border =
      FilterChipDefaults.filterChipBorder(
        enabled = true,
        selected = selected,
        borderColor = MaterialTheme.colorScheme.outlineVariant,
        selectedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
      ),
    modifier = Modifier.testTag(testTag),
  )
}

@Composable
private fun EmptyTasksState(
  filter: TaskFilter,
  modifier: Modifier = Modifier,
) {
  val titleRes =
    when (filter) {
      TaskFilter.ALL -> R.string.empty_all_title
      TaskFilter.ACTIVE -> R.string.empty_active_title
      TaskFilter.COMPLETED -> R.string.empty_completed_title
    }
  val descRes =
    when (filter) {
      TaskFilter.ALL -> R.string.empty_all_desc
      TaskFilter.ACTIVE -> R.string.empty_active_desc
      TaskFilter.COMPLETED -> R.string.empty_completed_desc
    }

  val previewPainter =
    if (LocalInspectionMode.current) {
      painterResource(R.drawable.img_empty_tasks)
    } else {
      null
    }

  Column(
    modifier = modifier.testTag("empty_state"),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    AsyncImage(
      model = R.drawable.img_empty_tasks,
      contentDescription = stringResource(R.string.empty_illustration_cd),
      placeholder = previewPainter,
      error = previewPainter,
      modifier =
        Modifier.widthIn(max = 260.dp)
          .fillMaxWidth(0.75f)
          .aspectRatio(4f / 3f)
          .clip(RoundedCornerShape(24.dp)),
      contentScale = ContentScale.Crop,
    )
    Spacer(modifier = Modifier.height(20.dp))
    Text(
      text = stringResource(titleRes),
      style = MaterialTheme.typography.titleLarge,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
      text = stringResource(descRes),
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
      modifier = Modifier.widthIn(max = 320.dp),
    )
    Spacer(modifier = Modifier.height(32.dp))
  }
}

@Preview(showBackground = true)
@Composable
private fun SoViecScreenPreview() {
  SoViecTheme {
    val sample =
      listOf(
        TaskEntity(id = 1, title = "Ôn tập Jetpack Compose bài 4", isCompleted = false),
        TaskEntity(id = 2, title = "Nộp báo cáo môn Lập trình di động", isCompleted = true),
        TaskEntity(id = 3, title = "Mua vở ghi chép mới", isCompleted = false),
      )
    SoViecScreen(
      uiState =
        TaskUiState(
          tasks = sample,
          filteredTasks = sample,
          totalCount = 3,
          activeCount = 2,
          completedCount = 1,
          isLoading = false,
        ),
      snackbarHostState = remember { SnackbarHostState() },
      onInputChanged = {},
      onClearInput = {},
      onAddTask = {},
      onFilterSelected = {},
      onToggleTask = {},
      onDeleteTask = {},
    )
  }
}
