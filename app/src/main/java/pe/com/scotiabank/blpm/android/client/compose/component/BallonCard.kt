package pe.com.scotiabank.blpm.android.client.compose.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.IconButton
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import coil3.compose.AsyncImage
import com.scotiabank.canvascore.compose.ui.component.buttons.CanvasTextButton
import com.scotiabank.canvascore.compose.ui.component.cards.ActionCardCloseIconState
import com.scotiabank.canvascore.compose.ui.component.cards.CanvasActionCardType
import com.scotiabank.canvascore.compose.ui.component.texts.CanvasText
import com.scotiabank.canvascore.compose.ui.m3theme.CanvasTheme
import pe.com.scotiabank.blpm.android.client.util.string.EMPTY
import pe.com.scotiabank.blpm.android.domain.util.Constant
import pe.com.scotiabank.blpm.android.ui.R

/**
We create this component because the ActionCard of CanvasCore doesn't support dynamic images from urls
 */

@Composable
fun BalloonCard(
    body: AnnotatedString,
    image: String?,
    @DrawableRes fallbackImage: Int,
    actionContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    eyebrow: String? = null,
    actionCardType: CanvasActionCardType = CanvasActionCardType.White,
    closeIconState: ActionCardCloseIconState = ActionCardCloseIconState.Disabled,
) {
    Card(
        modifier = modifier.semantics(mergeDescendants = false) {},
        shape = RoundedCornerShape(CanvasTheme.shapeSemantic.borderRadius200),
        border = BorderStroke(CanvasTheme.shapeSemantic.borderSize100, getBorderColorByType(actionCardType)),
        colors = CardColors(
            containerColor = getBackgroundColorByType(actionCardType),
            contentColor = contentColorFor(CanvasTheme.colorComponent.actionCardColors.actionCardTextDefault),
            disabledContainerColor = getBackgroundColorByType(actionCardType),
            disabledContentColor = contentColorFor(CanvasTheme.colorComponent.actionCardColors.actionCardTextDefault),
        ),
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Max)) {
            Column(modifier = Modifier
                .padding(
                    top = CanvasTheme.shapeSemantic.space300,
                    bottom = CanvasTheme.shapeSemantic.space300,
                    start = CanvasTheme.shapeSemantic.space300,
                    end = CanvasTheme.shapeComponent.actionCardBodySpacing,
                )
                .weight(Constant.MAX_WEIGHT)
                .semantics { isTraversalGroup = true }
            ) {

                title?.let {
                    eyebrow?.let {
                        CanvasText(
                            modifier = Modifier.padding(bottom = CanvasTheme.shapeComponent.actionCardHeadingSpacing),
                            text = eyebrow,
                            style = CanvasTheme.typographySemantic.legal100,
                            color = CanvasTheme.colorComponent.actionCardColors.actionCardTextDefault,
                        )
                    }
                    CanvasText(
                        modifier = Modifier.padding(bottom = CanvasTheme.shapeComponent.actionCardBodySpacing),
                        text = title,
                        style = CanvasTheme.typographySemantic.headline100,
                        color = CanvasTheme.colorComponent.actionCardColors.actionCardTextDefault,
                    )
                }

                CanvasText(
                    text = body,
                    style = CanvasTheme.typographySemantic.caption100,
                    color = CanvasTheme.colorComponent.actionCardColors.actionCardTextDefault,
                )

                actionContent()
            }

            Column(horizontalAlignment = Alignment.End) {

                Column(modifier = Modifier.weight(Constant.MAX_WEIGHT)) {
                    if (closeIconState is ActionCardCloseIconState.Enabled) {
                        IconButton(
                            modifier = Modifier
                                .padding(
                                    top = CanvasTheme.shapeComponent.actionCardCloseIconPadding,
                                    end = CanvasTheme.shapeComponent.actionCardCloseIconPadding,
                                ),
                            onClick = { closeIconState.onClick?.invoke() },
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_close_18_black),
                                contentDescription = closeIconState.contentDescription,
                                colorFilter = ColorFilter.tint(color = CanvasTheme.colorSemantic.iconDefault),
                            )
                        }
                    }
                }

                AsyncImage(
                    modifier = Modifier.size(CanvasTheme.shapeComponent.actionCardImageSize),
                    contentScale = ContentScale.Crop,
                    model = image,
                    error = painterResource(fallbackImage),
                    fallback = painterResource(fallbackImage),
                    contentDescription = String.EMPTY,
                )
            }
        }
    }
}

@Composable
private fun getBackgroundColorByType(actionCardType: CanvasActionCardType): Color {
    return when (actionCardType) {
        CanvasActionCardType.White -> CanvasTheme.colorComponent.actionCardColors.actionCardBackgroundWhite
        CanvasActionCardType.Gray -> CanvasTheme.colorComponent.actionCardColors.actionCardBackgroundGray
        CanvasActionCardType.Purple -> CanvasTheme.colorComponent.actionCardColors.actionCardBackgroundPurple
    }
}

@Composable
private fun getBorderColorByType(actionCardType: CanvasActionCardType): Color {
    return when (actionCardType) {
        CanvasActionCardType.White -> CanvasTheme.colorComponent.actionCardColors.actionCardBorderWhite
        CanvasActionCardType.Gray -> CanvasTheme.colorComponent.actionCardColors.actionCardBorderGray
        CanvasActionCardType.Purple -> CanvasTheme.colorComponent.actionCardColors.actionCardBorderPurple
    }
}

@Preview
@Composable
fun BalloonCardPreview() {
    BaseScreen {
        BalloonCard(
            modifier = Modifier,
            body = AnnotatedString("Abre una Cuenta FREE sin monto mínimo de apertura y disfruta de la única cuenta que #NoCobraNada"),
            image = null,
            fallbackImage = R.drawable.ic_pig,
            actionCardType = CanvasActionCardType.White,
            closeIconState = ActionCardCloseIconState.Enabled(contentDescription = String.EMPTY, onClick = {}),
            title = null,
            eyebrow = null,
            actionContent = { CanvasTextButton("Me interesa") { } },
        )
    }
}