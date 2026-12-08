package com.composecheatsheet.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight

object KotlinSyntaxHighlighter {

  private val KeywordColor = Color(0xFFF472B6)
  private val AnnotationColor = Color(0xFFFBBF24)
  private val StringColor = Color(0xFF86EFAC)
  private val CommentColor = Color(0xFF7C8599)
  private val NumberColor = Color(0xFF93C5FD)
  private val TypeColor = Color(0xFFC0C1FF)

  private val TokenRegex = Regex(
    """(//[^\n]*|/\*[\s\S]*?\*/)|("(?:\\.|[^"\\])*")|(@[A-Za-z_][A-Za-z0-9_]*)|\b(package|import|fun|val|var|by|when|if|else|for|in|return|object|class|data|enum|true|false|null|private|override|suspend)\b|\b([A-Z][A-Za-z0-9_]*)\b|\b(\d+(?:\.\d+)?)\b"""
  )

  fun highlight(code: String): AnnotatedString = buildAnnotatedString {
    append(code)
    for (match in TokenRegex.findAll(code)) {
      val range = match.range
      val start = range.first
      val end = range.last + 1
      val style = when {
        match.groups[1] != null -> SpanStyle(color = CommentColor)
        match.groups[2] != null -> SpanStyle(color = StringColor)
        match.groups[3] != null -> SpanStyle(color = AnnotationColor, fontWeight = FontWeight.SemiBold)
        match.groups[4] != null -> SpanStyle(color = KeywordColor, fontWeight = FontWeight.SemiBold)
        match.groups[5] != null -> SpanStyle(color = TypeColor)
        match.groups[6] != null -> SpanStyle(color = NumberColor)
        else -> null
      }
      if (style != null) {
        addStyle(style, start, end)
      }
    }
  }
}
