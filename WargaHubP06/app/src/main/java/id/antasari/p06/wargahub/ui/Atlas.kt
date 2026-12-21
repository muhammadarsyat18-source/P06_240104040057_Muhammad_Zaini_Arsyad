package id.antasari.p06.wargahub.ui

import id.antasari.p06.wargahub.domain.Status
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

private val Gold = Color(0xFFFFD166)
private val Night = Color(0xFF182557)

@Composable
fun Brand() {
    Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(36.dp).background(Night, RoundedCornerShape(10.dp)), contentAlignment=Alignment.Center) {
            Icon(Icons.Rounded.LocationOn, null, tint=Gold, modifier=Modifier.size(25.dp))
        }
        Text("WargaHub", style=MaterialTheme.typography.titleLarge, fontWeight=FontWeight.ExtraBold)
    }
}

// Ilustrasi abstrak untuk simulasi lokal. Tidak membaca koordinat perangkat.
@Composable
fun Neighborhood() {
    Canvas(Modifier.fillMaxWidth().aspectRatio(1.47f).clip(RoundedCornerShape(18.dp))
        .background(Brush.linearGradient(listOf(Color(0xFF293981), Night)))) {
        val w=size.width
        val h=size.height
        fun at(x: Float,y: Float)=Offset(x*w,y*h)
        fun street(x:Float,y:Float,xx:Float,yy:Float,d:Float=0.034f) {
            drawLine(Color(0xFF4357A7),at(x,y),at(xx,yy),h*d)
        }
        for (i in -2..6) {
            street(i*.23f,-.1f,i*.23f-.25f,1.1f)
            street(-.1f,i*.29f,1.1f,i*.29f+.44f)
        }
        street(-.1f,.39f,1.1f,.83f,.072f)
        street(.56f,-.1f,.31f,1.1f,.07f)
        val route=Path().apply {
            moveTo(-w*.1f,h*.76f)
            cubicTo(w*.04f,h*1.1f,w*.28f,h*.3f,w*.43f,h*.67f)
            cubicTo(w*.55f,h*.94f,w*.71f,h*.99f,w*1.06f,h*.42f)
        }
        drawPath(route,Color(0xFF79ACFA),style=Stroke(h*.11f,cap=StrokeCap.Round))
        drawPath(route,Color(0xFFE5F1FF),style=Stroke(h*.01f,pathEffect=PathEffect.dashPathEffect(floatArrayOf(h*.04f,h*.04f))))
        for (p in listOf(at(.16f,.35f),at(.83f,.28f),at(.32f,.86f))) {
            drawCircle(Color(0xFF627BDB),h*.067f,p)
            drawCircle(Color.White,h*.023f,p)
        }
        val c=at(.52f,.37f)
        val r=h*.185f
        drawOval(Color(0xFF101B45),at(.52f,.72f)-Offset(r*.6f,r*.15f),Size(r*1.2f,r*.33f))
        drawPath(Path().apply {
            moveTo(c.x,c.y+1.9f*r)
            lineTo(c.x-.853f*r,c.y+.52f*r)
            arcTo(Rect(c,r),149f,242f,false)
            close()
        },Gold)
        drawCircle(Night,r*.52f,c)
        drawCircle(Color.White,r*.24f,c)
    }
}

@Composable
fun Overview(feed: Feed) {
    val counts=Status.entries.map { status -> feed.rows.count { it.status==status.name } }
    val colors=listOf(Gold,Color(0xFF96B8FF),Color(0xFF85DFCD))
    val labels=listOf("Baru","Diproses","Selesai")
    Surface(color=Night, contentColor=Color.White, shape=MaterialTheme.shapes.large) {
        Column(Modifier.fillMaxWidth().padding(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
            Text("Total laporan: ${feed.rows.size}",style=MaterialTheme.typography.titleLarge)
            Row(Modifier.fillMaxWidth().height(8.dp).clip(MaterialTheme.shapes.small)
                .background(Color(0xFF394676)),horizontalArrangement=Arrangement.spacedBy(4.dp)) {
                counts.forEachIndexed { i,n ->
                    if(n>0) Spacer(Modifier.weight(n.toFloat()).fillMaxHeight().background(colors[i]))
                }
            }
            labels.forEachIndexed { i,label ->
                Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).background(colors[i],RoundedCornerShape(3.dp)))
                    Spacer(Modifier.width(10.dp))
                    Text(label,modifier=Modifier.weight(1f))
                    Text(counts[i].toString(),fontWeight=FontWeight.Bold)
                }
            }
        }
    }
}
