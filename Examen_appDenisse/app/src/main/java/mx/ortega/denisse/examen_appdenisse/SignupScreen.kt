package mx.ortega.denisse.examen_appdenisse

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.ortega.denisse.examen_appdenisse.ui.theme.Examen_appDenisseTheme

@Composable
fun SignupScreen(onNavigateBack: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    var nameError by rememberSaveable { mutableStateOf(false) }
    var emailError by rememberSaveable { mutableStateOf(false) }
    var passwordError by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .imePadding()
            .systemBarsPadding()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Regresar",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.clickable(onClick = onNavigateBack)
            )
            Spacer(Modifier.width(8.dp))
            Text(text = "Regresar")
        }

        Text(
            text = "Create your account",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Signup",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(32.dp))

        CustomTextField(
            value = name,
            onValueChange = { name = it },
            label = "Name",
            isError = nameError,
            errorMessage = if (nameError) "El nombre es requerido" else null
        )
        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            isError = emailError,
            errorMessage = if (emailError) "El email es requerido o el formato es incorrecto" else null
        )
        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            isError = passwordError,
            errorMessage = if (passwordError) "La contraseña es requerida y debe tener al menos 6 caracteres" else null,
            isPassword = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = "Confirm Password",
            isError = confirmPasswordError,
            errorMessage = if (confirmPasswordError) "La confirmación es requerida y debe coincidir con la contraseña" else null,
            isPassword = true
        )
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                nameError = name.isBlank()
                emailError = email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                passwordError = password.isBlank() || password.length < 6
                confirmPasswordError = confirmPassword.isBlank() || password != confirmPassword

                if (!nameError && !emailError && !passwordError && !confirmPasswordError) {
                    Log.d("SIGNUP", "Registro exitoso para $email")
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Signup", style = MaterialTheme.typography.titleMedium)
        }

        // --- Botones Sociales ---
        Spacer(modifier = Modifier.height(24.dp))
        Divider(modifier = Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
        Text("Or", modifier = Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)

        // Botón de Facebook
        Button(
            onClick = { Log.d("SocialLogin", "Login with Facebook clicked") },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ima2), 
                contentDescription = "Facebook icon",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Login with Facebook", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Botón de Google
        OutlinedButton(
            onClick = { Log.d("SocialLogin", "Login with Google clicked") },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.onSurfaceVariant)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ima1),
                contentDescription = "Google icon",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Login with Google")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignupScreenPreview() {
    Examen_appDenisseTheme {
        SignupScreen(onNavigateBack = {})
    }
}