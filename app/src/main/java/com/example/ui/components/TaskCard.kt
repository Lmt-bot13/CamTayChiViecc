package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.TaskEntity
import com.example.ui.DateFormatter

@Composable
fun TaskCard(
  task: TaskEntity,
  onToggle: () -> Unit,
  onDelete: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val timestampLabel =
    remember(task.createdAt) { DateFormatter.formatTaskTimestamp(context, task.createdAt) }

  val containerColor by
    animateColorAsState(
      targetValue =
        if (task.isCompleted) {
          MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
        } else {
          MaterialTheme.colorScheme.surface
        },
      animationSpec = tween(durationMillis = 180),
      label = "task_card_bg",
    )

  val borderColor by
    animateColorAsState(
      targetValue =
        if (task.isCompleted) {
          MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
        } else {
          MaterialTheme.colorScheme.outlineVariant
        },
      animationSpec = tween(durationMillis = 180),
      label = "task_card_border",
    )

  val titleColor by
    animateColorAsState(
      targetValue =
        if (task.isCompleted) {
          MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.72f)
        } else {
          MaterialTheme.colorScheme.onSurface
        },
      animationSpec = tween(durationMillis = 180),
      label = "task_title_color",
    )

  val toggleDescription =
    if (task.isCompleted) {
      stringResource(R.string.action_mark_incomplete_cd)
    } else {
      stringResource(R.string.action_mark_complete_cd)
    }

  Surface(
    modifier = modifier.fillMaxWidth().testTag("task_item_card_${task.id}"),
    shape = RoundedCornerShape(16.dp),
    color = containerColor,
    border = BorderStroke(1.dp, borderColor),
    shadowElevation = if (task.isCompleted) 0.dp else 1.5.dp,
  ) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .clickable(
            role = Role.Checkbox,
            onClick = onToggle,
          )
          .padding(start = 6.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Checkbox(
        checked = task.isCompleted,
        onCheckedChange = { onToggle() },
        colors =
          CheckboxDefaults.colors(
            checkedColor = MaterialTheme.colorScheme.primary,
            uncheckedColor = MaterialTheme.colorScheme.outline,
            checkmarkColor = MaterialTheme.colorScheme.onPrimary,
          ),
        modifier =
          Modifier.testTag("task_checkbox_${task.id}").semantics {
            contentDescription = toggleDescription
          },
      )

      Column(
        modifier = Modifier.weight(1f).padding(end = 6.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        Text(
          text = task.title,
          style = MaterialTheme.typography.bodyLarge,
          color = titleColor,
          textDecoration =
            if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
          maxLines = 4,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = timestampLabel,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
        )
      }

      IconButton(
        onClick = onDelete,
        modifier = Modifier.testTag("task_delete_button_${task.id}"),
      ) {
        Icon(
          imageVector = Icons.Outlined.DeleteOutline,
          contentDescription = stringResource(R.string.action_delete_cd),
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(22.dp),
        )
      }
    }
  }
}
