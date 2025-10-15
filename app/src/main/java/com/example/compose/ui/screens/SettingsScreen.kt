package com.example.compose.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.R
import androidx.compose.foundation.layout.*

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    Scaffold { inner ->
        Column(
            modifier = modifier
                .padding(inner)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(id = R.string.settings),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(end = 10.dp)
                )
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = stringResource(id = R.string.settings_icon_description)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = stringResource(id = R.string.settings_profile_image), fontSize = 18.sp)
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = stringResource(id = R.string.settings_profile_image),
                    modifier = Modifier.padding(end = 10.dp).height(34.dp).clickable { }
                )
            }

            var consent by remember { mutableStateOf(false) }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = stringResource(id = R.string.settings_consent), fontSize = 18.sp)
                Checkbox(checked = consent, onCheckedChange = { consent = it }, modifier = Modifier.padding(end = 10.dp))
            }

            var mobileData by remember { mutableStateOf(false) }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = stringResource(id = R.string.settings_mobile_data), fontSize = 18.sp)
                Switch(checked = mobileData, onCheckedChange = { mobileData = it }, modifier = Modifier.padding(end = 10.dp))
            }

            var size by remember { mutableStateOf(0.5f) }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = stringResource(id = R.string.settings_text_size), fontSize = 18.sp)
                Slider(
                    value = size,
                    onValueChange = { size = it },
                    steps = 2,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp).weight(1f)
                )
            }

            var selected by remember { mutableStateOf("PayPal") }
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Text(text = stringResource(id = R.string.payment_method), modifier = Modifier.padding(bottom = 8.dp))
                listOf("PayPal", "Credit Card", "Bank Transfer").forEach { method ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                        RadioButton(selected = selected == method, onClick = { selected = method })
                        Text(text = method, modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }

            var show by remember { mutableStateOf(false) }
            Button(onClick = { show = true }, modifier = Modifier.padding(16.dp)) {
                Text(text = stringResource(id = R.string.sign_out))
            }
            if (show) {
                AlertDialog(
                    onDismissRequest = { show = false },
                    title = { Text(text = stringResource(id = R.string.alert_title)) },
                    text = { Text(text = stringResource(id = R.string.alert_message)) },
                    confirmButton = {
                        Button(onClick = { show = false }) { Text(text = stringResource(id = R.string.ok)) }
                    },
                    dismissButton = {
                        Button(onClick = { show = false }) { Text(text = stringResource(id = R.string.cancel)) }
                    }
                )
            }
        }
    }
}
