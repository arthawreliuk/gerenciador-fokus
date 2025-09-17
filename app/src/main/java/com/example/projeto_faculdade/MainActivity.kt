package com.example.projeto_faculdade

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projeto_faculdade.ui.theme.ProjetofaculdadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetofaculdadeTheme {
                Surface(Modifier.fillMaxSize()) {
                    LoginScreen { email, _ ->
                        Toast.makeText(this, "Logado: $email", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLogin: (email: String, password: String) -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passError by rememberSaveable { mutableStateOf<String?>(null) }

    fun validateEmail(value: String): String? {
        val ok = android.util.Patterns.EMAIL_ADDRESS.matcher(value).matches()
        return if (ok) null else "E-mail inválido"
    }
    fun validatePassword(value: String): String? =
        if (value.length >= 6) null else "Mínimo 6 caracteres"

    // valida quando digita
    LaunchedEffect(email) { emailError = if (email.isBlank()) null else validateEmail(email) }
    LaunchedEffect(password) { passError = if (password.isBlank()) null else validatePassword(password) }

    val canSubmit = email.isNotBlank() && password.isNotBlank() &&
            emailError == null && passError == null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Entrar", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            placeholder = { Text("seuemail@exemplo.com") },
            isError = emailError != null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth()
        )
        if (emailError != null) Text(emailError!!, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Senha") },
            isError = passError != null,
            singleLine = true,
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (showPassword) "Ocultar senha" else "Mostrar senha"
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { if (canSubmit) onLogin(email, password) }),
            modifier = Modifier.fillMaxWidth()
        )
        if (passError != null) Text(passError!!, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { onLogin(email, password) },
            enabled = canSubmit,
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) { Text("Entrar") }

        Spacer(Modifier.height(12.dp))
        TextButton(onClick = { /* TODO: recuperar senha */ }, modifier = Modifier.align(Alignment.End)) {
            Text("Esqueci minha senha")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    ProjetofaculdadeTheme {
        Surface(Modifier.fillMaxSize()) {
            LoginScreen { _, _ -> }
        }
    }
}
