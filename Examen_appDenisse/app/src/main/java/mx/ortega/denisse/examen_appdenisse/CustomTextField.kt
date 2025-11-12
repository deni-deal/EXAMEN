package mx.ortega.denisse.examen_appdenisse

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.ortega.denisse.examen_appdenisse.ui.theme.ErrorRed // Importado
import mx.ortega.denisse.examen_appdenisse.ui.theme.PrimaryBlue // Importado
import mx.ortega.denisse.examen_appdenisse.ui.theme.Examen_appDenisseTheme


@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isError: Boolean,
    errorMessage: String? = null,
    isPassword: Boolean = false
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            isError = isError,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isPassword) KeyboardType.Password else KeyboardType.Text
            ),
            visualTransformation = when {
                isPassword && !passwordVisible -> PasswordVisualTransformation()
                else -> VisualTransformation.None
            },
            trailingIcon = if (isPassword) {
                {
                    val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    val description = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña"

                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = description)
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = if (isError) ErrorRed else PrimaryBlue,
                unfocusedBorderColor = if (isError) ErrorRed else MaterialTheme.colorScheme.outlineVariant,

                errorTextColor = ErrorRed,

                errorLabelColor = ErrorRed,

                errorSupportingTextColor = ErrorRed
            )
        )

        // Mensaje de Error, visible y legible (cumple la rúbrica)
        if (isError && errorMessage != null) {
            Text(
                text = errorMessage,
                color = ErrorRed, // Usando el color #D32F2F
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

// Preview para ver el componente
@Preview(showBackground = true)
@Composable
fun CustomTextFieldPreview() {
    Examen_appDenisseTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            CustomTextField(
                value = "denisse@mail.com",
                onValueChange = {},
                label = "Email (Normal)",
                isError = false
            )
            Spacer(modifier = Modifier.height(10.dp))
            CustomTextField(
                value = "password123",
                onValueChange = {},
                label = "Contraseña (Error)",
                isError = true,
                errorMessage = "La contraseña es muy corta",
                isPassword = true
            )
        }
    }
}