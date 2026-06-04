/*
 * Copyright 2011-2026 Mark Injerd
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.pilot51.voicenotify.ui.dialog.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pilot51.voicenotify.AppTheme
import com.pilot51.voicenotify.R
import com.pilot51.voicenotify.Service
import com.pilot51.voicenotify.ui.VNPreview
import com.pilot51.voicenotify.ui.dialog.TextEditDialog

@Composable
fun SuspendTimerDialog(onDismiss: () -> Unit) {
	var showCustomInput by remember { mutableStateOf(false) }

	if (showCustomInput) {
		TextEditDialog(
			titleRes = R.string.pause_for,
			messageRes = R.string.pause_custom_dialog_msg,
			initialText = "",
			keyboardType = KeyboardType.Number,
			onDismiss = onDismiss
		) { input ->
			val minutes = input.toLongOrNull()?.takeIf { it > 0 }
			if (minutes != null) {
				Service.suspendFor(minutes)
				onDismiss()
				true
			} else {
				false
			}
		}
		return
	}

	AlertDialog(
		onDismissRequest = onDismiss,
		confirmButton = {},
		dismissButton = {
			TextButton(onClick = onDismiss) {
				Text(stringResource(android.R.string.cancel))
			}
		},
		title = { Text(stringResource(R.string.pause_for)) },
		text = {
			Column {
				listOf(
					stringResource(R.string.pause_15_min) to 15L,
					stringResource(R.string.pause_30_min) to 30L,
					stringResource(R.string.pause_1_hour) to 60L,
					stringResource(R.string.pause_2_hours) to 120L,
				).forEach { (label, minutes) ->
					Text(
						text = label,
						fontSize = 16.sp,
						modifier = Modifier
							.fillMaxWidth()
							.clickable {
								Service.suspendFor(minutes)
								onDismiss()
							}
							.padding(vertical = 12.dp, horizontal = 8.dp)
					)
				}
				Text(
					text = stringResource(R.string.pause_custom),
					fontSize = 16.sp,
					modifier = Modifier
						.fillMaxWidth()
						.clickable { showCustomInput = true }
						.padding(vertical = 12.dp, horizontal = 8.dp)
				)
				Text(
					text = stringResource(R.string.pause_indefinitely),
					fontSize = 16.sp,
					modifier = Modifier
						.fillMaxWidth()
						.clickable {
							Service.suspendIndefinitely()
							onDismiss()
						}
						.padding(vertical = 12.dp, horizontal = 8.dp)
				)
			}
		}
	)
}

@VNPreview
@Composable
private fun SuspendTimerDialogPreview() {
	AppTheme {
		SuspendTimerDialog {}
	}
}
