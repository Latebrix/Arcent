package tech.arcent.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tech.arcent.R

@Composable
internal fun LandingSection(
    onGoogle: () -> Unit,
    onLocal: () -> Unit,
) {
    Button(
        onClick = { onGoogle() },
        enabled = false,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFF3A3A3C)),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = Color(0xFF799C92),
                disabledContainerColor = Color(0xFF2C2C2E),
                disabledContentColor = Color(0xFF8A8A8E),
            ),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.fillMaxWidth().height(56.dp),
    ) {
        Icon(
            painter = painterResource(id = R.drawable.google),
            contentDescription = null,
            tint = Color(0xFF8A8A8E),
            modifier = Modifier.size(20.dp),
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = stringResource(R.string.action_sign_with_google),
            fontSize = 15.sp,
            color = Color(0xFF8A8A8E),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
        Spacer(Modifier.width(10.dp))
        Surface(
            color = Color(0xFF3A3A3C),
            shape = RoundedCornerShape(8.dp),
        ) {
            Text(
                text = stringResource(R.string.auth_google_unavailable),
                color = Color(0xFFB0B0B0),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            )
        }
    }
    Spacer(Modifier.height(20.dp))
    /*
     * locally hosted
     */
    OutlinedButton(
        onClick = { onLocal() },
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.secondaryContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondaryContainer),
    ) {
        Icon(
            painter = painterResource(id = R.drawable.sqlite_logo),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.size(18.dp),
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = stringResource(R.string.provider_sqlite_local),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.secondaryContainer,
        )
    }
    Spacer(Modifier.height(32.dp))
    FooterText()
}

/*
 * Footer Text
 */
@Composable
internal fun FooterText() {
    val accent = Color(0xFF799C92)

    val termsPrefix = stringResource(R.string.terms_prefix)
    val termsService = stringResource(R.string.terms_service)
    val privacyPolicy = stringResource(R.string.privacy_policy)
    val annotated: AnnotatedString =
        remember(termsPrefix, termsService, privacyPolicy) {
            buildAnnotatedString {
                append(termsPrefix)
                pushStringAnnotation(tag = "terms", annotation = "terms")
                withStyle(SpanStyle(color = accent, fontWeight = FontWeight.Medium)) { append(termsService) }
                pop()
                append(" & ")
                pushStringAnnotation(tag = "privacy", annotation = "privacy")
                withStyle(SpanStyle(color = accent, fontWeight = FontWeight.Medium)) { append(privacyPolicy) }
                pop()
            }
        }
    val uriHandler = LocalUriHandler.current
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        ClickableText(
            text = annotated,
            modifier = Modifier.fillMaxWidth(),
            style =
                MaterialTheme.typography.bodySmall.copy(
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFFB0B0B0),
                ),
        ) { offset ->
            annotated.getStringAnnotations(start = offset, end = offset).firstOrNull()?.let { ann ->
                /*
                 * External pages wh/en clicked
                 */
                when (ann.tag) {
                    "terms" -> uriHandler.openUri("https://arcent-app-website.vercel.app/terms")
                    "privacy" -> uriHandler.openUri("https://arcent-app-website.vercel.app/privacy")
                }
            }
        }
    }
}
