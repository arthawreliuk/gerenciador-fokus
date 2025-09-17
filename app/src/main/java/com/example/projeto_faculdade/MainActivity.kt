package com.example.projeto_faculdade

import androidx.compose.material3.OutlinedTextFieldDefaults
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projeto_faculdade.ui.theme.ProjetofaculdadeTheme

// Cores
private val FieldBorder = Color(0xFFE5E5EA)
private val Hint = Color(0xFF9A9AA0)
private val Subtitle = Color(0x99000000)
private val PrimaryGray = Color(0xFF7A7A7A)
private val DisabledGray = Color(0xFFE9E9EB)
private val White = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetofaculdadeTheme {
                Surface(Modifier.fillMaxSize(), color = White) {
                    LoginScreen95(
                        onLogin = { email, _ ->
                            Toast.makeText(this, "Logado: $email", Toast.LENGTH_SHORT).show()
                        },
                        onForgot = { /* TODO */ },
                        onCreateAccount = { /* TODO */ }
                    )
                }
            }
        }
    }
}

@Composable
fun LoginScreen95(
    onLogin: (String, String) -> Unit,
    onForgot: () -> Unit,
    onCreateAccount: () -> Unit,
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passError by rememberSaveable { mutableStateOf<String?>(null) }

    fun validateEmail(v: String) =
        if (android.util.Patterns.EMAIL_ADDRESS.matcher(v).matches()) null else "E-mail inválido"
    fun validatePassword(v: String) = if (v.length >= 6) null else "Mínimo 6 caracteres"

    LaunchedEffect(email) { emailError = if (email.isBlank()) null else validateEmail(email) }
    LaunchedEffect(password) { passError = if (password.isBlank()) null else validatePassword(password) }

    val canSubmit = email.isNotBlank() && password.isNotBlank() && emailError == null && passError == null
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(44.dp))

        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) { Text("▴", color = Color.White, fontSize = 26.sp) }

        Spacer(Modifier.height(18.dp))
        Text("Bem-vindo de volta", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Entre na sua conta para continuar", color = Subtitle, fontSize = 14.sp)

        Spacer(Modifier.height(28.dp))

        Row(Modifier.fillMaxWidth()) { Text("Email", fontSize = 13.sp) }
        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Digite seu email", color = Hint) },
            singleLine = true,
            isError = emailError != null,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = FieldBorder,
                focusedBorderColor = FieldBorder,
                focusedContainerColor = White,
                unfocusedContainerColor = White,
                cursorColor = Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (emailError != null) {
            Spacer(Modifier.height(4.dp))
            Text(emailError!!, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth()) { Text("Senha", fontSize = 13.sp) }
        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("••••••••", color = Hint) },
            singleLine = true,
            isError = passError != null,
            shape = RoundedCornerShape(14.dp),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (showPassword) "Ocultar senha" else "Mostrar senha"
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = FieldBorder,
                focusedBorderColor = FieldBorder,
                focusedContainerColor = White,
                unfocusedContainerColor = White,
                cursorColor = Color.Black
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { if (canSubmit) onLogin(email, password) }),
            modifier = Modifier.fillMaxWidth()
        )
        if (passError != null) {
            Spacer(Modifier.height(4.dp))
            Text(passError!!, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }

        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onForgot, modifier = Modifier.align(Alignment.End)) {
            Text("Esqueceu a senha?")
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = { onLogin(email, password) },
            enabled = canSubmit,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryGray,
                contentColor = White,
                disabledContainerColor = DisabledGray,
                disabledContentColor = White
            ),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) { Text("Entrar", fontSize = 16.sp) }

        Spacer(Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Text("Não tem uma conta? ")
            TextButton(onClick = onCreateAccount, contentPadding = PaddingValues(0.dp)) {
                Text("Criar conta", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun LoginPreview95() {
    ProjetofaculdadeTheme {
        Surface(Modifier.fillMaxSize(), color = White) {
            LoginScreen95(onLogin = { _, _ -> }, onForgot = {}, onCreateAccount = {})
        }
    }
}
