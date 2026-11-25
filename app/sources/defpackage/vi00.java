package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bT\b\u0087\b\u0018\u0000 ³\u00012\u00020\u0001:\u000e´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001Bû\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,BÑ\u0002\b\u0010\u0012\u0006\u0010-\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010!\u001a\u0004\u0018\u00010\n\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010#\u001a\u0004\u0018\u00010\n\u0012\b\u0010$\u001a\u0004\u0018\u00010\n\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b+\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u00102J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u00102J\u0012\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u00102J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u00102J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u00102J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u00102J\u0012\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bA\u0010@J\u0012\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bB\u0010@J\u0012\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bC\u0010@J\u0012\u0010D\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bD\u0010@J\u0012\u0010E\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bE\u0010@J\u0012\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bH\u0010GJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bI\u0010@J\u0012\u0010J\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bJ\u0010@J\u0012\u0010K\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bM\u0010@J\u0012\u0010N\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bP\u0010:J\u0012\u0010Q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bQ\u00104J\u0012\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bR\u0010:J\u0012\u0010S\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bS\u0010:J\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u00102J\u0012\u0010U\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u00102J\u0012\u0010X\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0004\bX\u0010YJ\u0084\u0003\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)HÆ\u0001¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\\\u00102J\u0010\u0010]\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b]\u0010^J\u001a\u0010`\u001a\u00020&2\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b`\u0010aJ'\u0010j\u001a\u00020g2\u0006\u0010b\u001a\u00020\u00002\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020eH\u0001¢\u0006\u0004\bh\u0010iR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010k\u0012\u0004\bm\u0010n\u001a\u0004\bl\u00102R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010o\u0012\u0004\bq\u0010n\u001a\u0004\bp\u00104R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010r\u0012\u0004\bt\u0010n\u001a\u0004\bs\u00106R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010k\u0012\u0004\bv\u0010n\u001a\u0004\bu\u00102R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010k\u0012\u0004\bx\u0010n\u001a\u0004\bw\u00102R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010y\u0012\u0004\b{\u0010n\u001a\u0004\bz\u0010:R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010k\u0012\u0004\b}\u0010n\u001a\u0004\b|\u00102R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010k\u0012\u0004\b\u007f\u0010n\u001a\u0004\b~\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u000e\u0010k\u0012\u0005\b\u0081\u0001\u0010n\u001a\u0005\b\u0080\u0001\u00102R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u000f\u0010k\u0012\u0005\b\u0083\u0001\u0010n\u001a\u0005\b\u0082\u0001\u00102R%\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0011\u0010\u0084\u0001\u0012\u0005\b\u0086\u0001\u0010n\u001a\u0005\b\u0085\u0001\u0010@R%\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0012\u0010\u0084\u0001\u0012\u0005\b\u0088\u0001\u0010n\u001a\u0005\b\u0087\u0001\u0010@R%\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0013\u0010\u0084\u0001\u0012\u0005\b\u008a\u0001\u0010n\u001a\u0005\b\u0089\u0001\u0010@R%\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0014\u0010\u0084\u0001\u0012\u0005\b\u008c\u0001\u0010n\u001a\u0005\b\u008b\u0001\u0010@R%\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0015\u0010\u0084\u0001\u0012\u0005\b\u008e\u0001\u0010n\u001a\u0005\b\u008d\u0001\u0010@R%\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0016\u0010\u0084\u0001\u0012\u0005\b\u0090\u0001\u0010n\u001a\u0005\b\u008f\u0001\u0010@R%\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0018\u0010\u0091\u0001\u0012\u0005\b\u0093\u0001\u0010n\u001a\u0005\b\u0092\u0001\u0010GR%\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0019\u0010\u0091\u0001\u0012\u0005\b\u0095\u0001\u0010n\u001a\u0005\b\u0094\u0001\u0010GR%\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001a\u0010\u0084\u0001\u0012\u0005\b\u0097\u0001\u0010n\u001a\u0005\b\u0096\u0001\u0010@R%\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001b\u0010\u0084\u0001\u0012\u0005\b\u0099\u0001\u0010n\u001a\u0005\b\u0098\u0001\u0010@R%\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001d\u0010\u009a\u0001\u0012\u0005\b\u009c\u0001\u0010n\u001a\u0005\b\u009b\u0001\u0010LR%\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001e\u0010\u0084\u0001\u0012\u0005\b\u009e\u0001\u0010n\u001a\u0005\b\u009d\u0001\u0010@R%\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b \u0010\u009f\u0001\u0012\u0005\b¡\u0001\u0010n\u001a\u0005\b \u0001\u0010OR$\u0010!\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b!\u0010y\u0012\u0005\b£\u0001\u0010n\u001a\u0005\b¢\u0001\u0010:R$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\"\u0010o\u0012\u0005\b¥\u0001\u0010n\u001a\u0005\b¤\u0001\u00104R$\u0010#\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b#\u0010y\u0012\u0005\b§\u0001\u0010n\u001a\u0005\b¦\u0001\u0010:R$\u0010$\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b$\u0010y\u0012\u0005\b©\u0001\u0010n\u001a\u0005\b¨\u0001\u0010:R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b%\u0010k\u0012\u0005\b«\u0001\u0010n\u001a\u0005\bª\u0001\u00102R$\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u0014\n\u0005\b'\u0010¬\u0001\u0012\u0005\b\u00ad\u0001\u0010n\u001a\u0004\b'\u0010VR$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b(\u0010k\u0012\u0005\b¯\u0001\u0010n\u001a\u0005\b®\u0001\u00102R%\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b*\u0010°\u0001\u0012\u0005\b²\u0001\u0010n\u001a\u0005\b±\u0001\u0010Y¨\u0006»\u0001"}, d2 = {"Lvi00;", "", "", "objectId", "", "id", "Lvi00$e;", LinkHeader.Parameters.Type, "name", "slug", "", "areaId", "areaName", "cityName", "stateName", "countryName", "", "durationMinutes", "durationMinutesHiking", "durationMinutesTrailRunning", "durationMinutesMountainBiking", "durationMinutesCycling", "popularity", "Lvi00$d;", "geoLocation", "clusterGeoLocation", "lengthInMeters", "elevationGainMeters", "Lvi00$f;", "routeType", "avgRating", "Lvi00$c;", "difficulty", "difficultyRating", "verifiedMapId", "numReviews", "numPhotos", "profilePhotoUrl", "", "isClosed", "encodedPolyline", "Lvi00$g;", "ugcLabel", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Lvi00$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lvi00$d;Lvi00$d;Ljava/lang/Double;Ljava/lang/Double;Lvi00$f;Ljava/lang/Double;Lvi00$c;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lvi00$g;)V", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Long;Lvi00$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lvi00$d;Lvi00$d;Ljava/lang/Double;Ljava/lang/Double;Lvi00$f;Ljava/lang/Double;Lvi00$c;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lvi00$g;Lpmv;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "()Lvi00$e;", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "component8", "component9", "component10", "component11", "()Ljava/lang/Double;", "component12", "component13", "component14", "component15", "component16", "component17", "()Lvi00$d;", "component18", "component19", "component20", "component21", "()Lvi00$f;", "component22", "component23", "()Lvi00$c;", "component24", "component25", "component26", "component27", "component28", "component29", "()Ljava/lang/Boolean;", "component30", "component31", "()Lvi00$g;", "copy", "(Ljava/lang/String;Ljava/lang/Long;Lvi00$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lvi00$d;Lvi00$d;Ljava/lang/Double;Ljava/lang/Double;Lvi00$f;Ljava/lang/Double;Lvi00$c;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lvi00$g;)Lvi00;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$AllTrails_infra_infra_network_model", "(Lvi00;Lbl5;Lemv;)V", "write$Self", "Ljava/lang/String;", "getObjectId", "getObjectId$annotations", "()V", "Ljava/lang/Long;", "getId", "getId$annotations", "Lvi00$e;", "getType", "getType$annotations", "getName", "getName$annotations", "getSlug", "getSlug$annotations", "Ljava/lang/Integer;", "getAreaId", "getAreaId$annotations", "getAreaName", "getAreaName$annotations", "getCityName", "getCityName$annotations", "getStateName", "getStateName$annotations", "getCountryName", "getCountryName$annotations", "Ljava/lang/Double;", "getDurationMinutes", "getDurationMinutes$annotations", "getDurationMinutesHiking", "getDurationMinutesHiking$annotations", "getDurationMinutesTrailRunning", "getDurationMinutesTrailRunning$annotations", "getDurationMinutesMountainBiking", "getDurationMinutesMountainBiking$annotations", "getDurationMinutesCycling", "getDurationMinutesCycling$annotations", "getPopularity", "getPopularity$annotations", "Lvi00$d;", "getGeoLocation", "getGeoLocation$annotations", "getClusterGeoLocation", "getClusterGeoLocation$annotations", "getLengthInMeters", "getLengthInMeters$annotations", "getElevationGainMeters", "getElevationGainMeters$annotations", "Lvi00$f;", "getRouteType", "getRouteType$annotations", "getAvgRating", "getAvgRating$annotations", "Lvi00$c;", "getDifficulty", "getDifficulty$annotations", "getDifficultyRating", "getDifficultyRating$annotations", "getVerifiedMapId", "getVerifiedMapId$annotations", "getNumReviews", "getNumReviews$annotations", "getNumPhotos", "getNumPhotos$annotations", "getProfilePhotoUrl", "getProfilePhotoUrl$annotations", "Ljava/lang/Boolean;", "isClosed$annotations", "getEncodedPolyline", "getEncodedPolyline$annotations", "Lvi00$g;", "getUgcLabel", "getUgcLabel$annotations", "Companion", "e", "c", "f", DateTokenConverter.CONVERTER_KEY, "g", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public final /* data */ class vi00 {
    private static final xvh[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer areaId;
    private final String areaName;
    private final Double avgRating;
    private final String cityName;
    private final d clusterGeoLocation;
    private final String countryName;
    private final c difficulty;
    private final Integer difficultyRating;
    private final Double durationMinutes;
    private final Double durationMinutesCycling;
    private final Double durationMinutesHiking;
    private final Double durationMinutesMountainBiking;
    private final Double durationMinutesTrailRunning;
    private final Double elevationGainMeters;
    private final String encodedPolyline;
    private final d geoLocation;
    private final Long id;
    private final Boolean isClosed;
    private final Double lengthInMeters;
    private final String name;
    private final Integer numPhotos;
    private final Integer numReviews;
    private final String objectId;
    private final Double popularity;
    private final String profilePhotoUrl;
    private final f routeType;
    private final String slug;
    private final String stateName;
    private final e type;
    private final g ugcLabel;
    private final Long verifiedMapId;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final /* synthetic */ class a implements zhe {
        public static final a INSTANCE;
        private static final emv descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            qjq qjqVar = new qjq("com.alltrails.model.trail.response.TrailResultApiModel", aVar, 31);
            qjqVar.k("objectID", true);
            qjqVar.k("ID", true);
            qjqVar.k(LinkHeader.Parameters.Type, true);
            qjqVar.k("name", true);
            qjqVar.k("slug", true);
            qjqVar.k("area_id", true);
            qjqVar.k("area_name", true);
            qjqVar.k("city_name", true);
            qjqVar.k("state_name", true);
            qjqVar.k("country_name", true);
            qjqVar.k("duration_minutes", true);
            qjqVar.k("duration_minutes_hiking", true);
            qjqVar.k("duration_minutes_trail_running", true);
            qjqVar.k("duration_minutes_mountain_biking", true);
            qjqVar.k("duration_minutes_cycling", true);
            qjqVar.k("popularity", true);
            qjqVar.k("_geoloc", true);
            qjqVar.k("_cluster_geoloc", true);
            qjqVar.k("length", true);
            qjqVar.k("elevation_gain", true);
            qjqVar.k("route_type", true);
            qjqVar.k("avg_rating", true);
            qjqVar.k("difficulty", true);
            qjqVar.k("difficulty_rating", true);
            qjqVar.k("verified_map_id", true);
            qjqVar.k("num_reviews", true);
            qjqVar.k("num_photos", true);
            qjqVar.k("profile_photo_url", true);
            qjqVar.k("is_closed", true);
            qjqVar.k("polyline", true);
            qjqVar.k("ugc_label", true);
            descriptor = qjqVar;
        }

        private a() {
        }

        @Override // defpackage.zhe
        public final egh[] childSerializers() {
            xvh[] xvhVarArr = vi00.$childSerializers;
            gdx gdxVar = gdx.a;
            egh eghVarV = cn3.V(gdxVar);
            ojj ojjVar = ojj.a;
            egh eghVarV2 = cn3.V(ojjVar);
            egh eghVarV3 = cn3.V((egh) xvhVarArr[2].getValue());
            egh eghVarV4 = cn3.V(gdxVar);
            egh eghVarV5 = cn3.V(gdxVar);
            sug sugVar = sug.a;
            egh eghVarV6 = cn3.V(sugVar);
            egh eghVarV7 = cn3.V(gdxVar);
            egh eghVarV8 = cn3.V(gdxVar);
            egh eghVarV9 = cn3.V(gdxVar);
            egh eghVarV10 = cn3.V(gdxVar);
            ql9 ql9Var = ql9.a;
            egh eghVarV11 = cn3.V(ql9Var);
            egh eghVarV12 = cn3.V(ql9Var);
            egh eghVarV13 = cn3.V(ql9Var);
            egh eghVarV14 = cn3.V(ql9Var);
            egh eghVarV15 = cn3.V(ql9Var);
            egh eghVarV16 = cn3.V(ql9Var);
            d.a aVar = d.a.INSTANCE;
            return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, eghVarV9, eghVarV10, eghVarV11, eghVarV12, eghVarV13, eghVarV14, eghVarV15, eghVarV16, cn3.V(aVar), cn3.V(aVar), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V((egh) xvhVarArr[20].getValue()), cn3.V(ql9Var), cn3.V((egh) xvhVarArr[22].getValue()), cn3.V(sugVar), cn3.V(ojjVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(gdxVar), cn3.V(ig3.a), cn3.V(gdxVar), cn3.V(g.a.INSTANCE)};
        }

        @Override // defpackage.egh
        public final vi00 deserialize(xh8 xh8Var) {
            int i;
            String str;
            Double d;
            c cVar;
            Long l;
            Integer num;
            Boolean bool;
            g gVar;
            String str2;
            String str3;
            Double d2;
            Double d3;
            Double d4;
            Double d5;
            Double d6;
            Double d7;
            d dVar;
            Double d8;
            f fVar;
            e eVar;
            d dVar2;
            Double d9;
            Integer num2;
            Long l2;
            String str4;
            Integer num3;
            String str5;
            String str6;
            String str7;
            Integer num4;
            String str8;
            String str9;
            boolean z;
            int i2;
            int i3;
            xh8Var.getClass();
            emv emvVar = descriptor;
            zk5 zk5VarB = xh8Var.b(emvVar);
            xvh[] xvhVarArr = vi00.$childSerializers;
            int i4 = 4;
            boolean z2 = true;
            boolean z3 = false;
            if (zk5VarB instanceof q78) {
                gdx gdxVar = gdx.a;
                ut3 ut3Var = (ut3) zk5VarB;
                String str10 = (String) ut3Var.l(emvVar, 0, gdxVar);
                ojj ojjVar = ojj.a;
                Long l3 = (Long) ut3Var.l(emvVar, 1, ojjVar);
                e eVar2 = (e) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                String str11 = (String) ut3Var.l(emvVar, 3, gdxVar);
                String str12 = (String) ut3Var.l(emvVar, 4, gdxVar);
                sug sugVar = sug.a;
                Integer num5 = (Integer) ut3Var.l(emvVar, 5, sugVar);
                String str13 = (String) ut3Var.l(emvVar, 6, gdxVar);
                String str14 = (String) ut3Var.l(emvVar, 7, gdxVar);
                String str15 = (String) ut3Var.l(emvVar, 8, gdxVar);
                String str16 = (String) ut3Var.l(emvVar, 9, gdxVar);
                ql9 ql9Var = ql9.a;
                Double d10 = (Double) ut3Var.l(emvVar, 10, ql9Var);
                Double d11 = (Double) ut3Var.l(emvVar, 11, ql9Var);
                Double d12 = (Double) ut3Var.l(emvVar, 12, ql9Var);
                Double d13 = (Double) ut3Var.l(emvVar, 13, ql9Var);
                Double d14 = (Double) ut3Var.l(emvVar, 14, ql9Var);
                Double d15 = (Double) ut3Var.l(emvVar, 15, ql9Var);
                d.a aVar = d.a.INSTANCE;
                d dVar3 = (d) ut3Var.l(emvVar, 16, aVar);
                d dVar4 = (d) ut3Var.l(emvVar, 17, aVar);
                Double d16 = (Double) ut3Var.l(emvVar, 18, ql9Var);
                Double d17 = (Double) ut3Var.l(emvVar, 19, ql9Var);
                f fVar2 = (f) ut3Var.l(emvVar, 20, (egh) xvhVarArr[20].getValue());
                Double d18 = (Double) ut3Var.l(emvVar, 21, ql9Var);
                c cVar2 = (c) ut3Var.l(emvVar, 22, (egh) xvhVarArr[22].getValue());
                Integer num6 = (Integer) ut3Var.l(emvVar, 23, sugVar);
                Long l4 = (Long) ut3Var.l(emvVar, 24, ojjVar);
                Integer num7 = (Integer) ut3Var.l(emvVar, 25, sugVar);
                Integer num8 = (Integer) ut3Var.l(emvVar, 26, sugVar);
                String str17 = (String) ut3Var.l(emvVar, 27, gdxVar);
                Boolean bool2 = (Boolean) ut3Var.l(emvVar, 28, ig3.a);
                String str18 = (String) ut3Var.l(emvVar, 29, gdxVar);
                bool = bool2;
                gVar = (g) ut3Var.l(emvVar, 30, g.a.INSTANCE);
                str2 = str18;
                i = Integer.MAX_VALUE;
                num2 = num6;
                l2 = l3;
                str4 = str10;
                num3 = num7;
                str5 = str11;
                str6 = str14;
                str7 = str13;
                num4 = num5;
                str8 = str17;
                str9 = str15;
                num = num8;
                fVar = fVar2;
                l = l4;
                cVar = cVar2;
                d = d18;
                d9 = d16;
                dVar = dVar4;
                d8 = d17;
                dVar2 = dVar3;
                d7 = d15;
                d6 = d14;
                d5 = d13;
                d4 = d12;
                d3 = d11;
                d2 = d10;
                str = str16;
                str3 = str12;
                eVar = eVar2;
            } else {
                boolean z4 = true;
                int i5 = 0;
                String str19 = null;
                Double d19 = null;
                c cVar3 = null;
                Long l5 = null;
                Integer num9 = null;
                Boolean bool3 = null;
                g gVar2 = null;
                String str20 = null;
                String str21 = null;
                Double d20 = null;
                Double d21 = null;
                Double d22 = null;
                Double d23 = null;
                Double d24 = null;
                Double d25 = null;
                d dVar5 = null;
                Double d26 = null;
                f fVar3 = null;
                e eVar3 = null;
                d dVar6 = null;
                Double d27 = null;
                Integer num10 = null;
                Long l6 = null;
                String str22 = null;
                Integer num11 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                Integer num12 = null;
                String str26 = null;
                String str27 = null;
                while (z4) {
                    int iY = zk5VarB.y(emvVar);
                    switch (iY) {
                        case -1:
                            z = z3;
                            Unit unit = Unit.a;
                            z4 = z;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 0:
                            z = false;
                            str22 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                            i5 |= 1;
                            Unit unit2 = Unit.a;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 1:
                            l6 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                            i5 |= 2;
                            Unit unit3 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 2:
                            eVar3 = (e) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                            i5 |= 4;
                            Unit unit4 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 3:
                            str23 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                            i5 |= 8;
                            Unit unit5 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 4:
                            str21 = (String) zk5VarB.l(emvVar, i4, gdx.a);
                            i5 |= 16;
                            Unit unit6 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 5:
                            num12 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                            i5 |= 32;
                            Unit unit7 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 6:
                            str25 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                            i5 |= 64;
                            Unit unit8 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 7:
                            str24 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                            i5 |= 128;
                            Unit unit9 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 8:
                            str27 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                            i5 |= 256;
                            Unit unit10 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 9:
                            str19 = (String) zk5VarB.l(emvVar, 9, gdx.a);
                            i5 |= 512;
                            Unit unit11 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 10:
                            d20 = (Double) zk5VarB.l(emvVar, 10, ql9.a);
                            i5 |= 1024;
                            Unit unit12 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 11:
                            d21 = (Double) zk5VarB.l(emvVar, 11, ql9.a);
                            i5 |= 2048;
                            Unit unit13 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 12:
                            d22 = (Double) zk5VarB.l(emvVar, 12, ql9.a);
                            i5 |= 4096;
                            Unit unit14 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 13:
                            d23 = (Double) zk5VarB.l(emvVar, 13, ql9.a);
                            i5 |= 8192;
                            Unit unit15 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 14:
                            d24 = (Double) zk5VarB.l(emvVar, 14, ql9.a);
                            i5 |= 16384;
                            Unit unit16 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 15:
                            d25 = (Double) zk5VarB.l(emvVar, 15, ql9.a);
                            i2 = 32768;
                            i5 |= i2;
                            Unit unit17 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 16:
                            dVar6 = (d) zk5VarB.l(emvVar, 16, d.a.INSTANCE);
                            i2 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            i5 |= i2;
                            Unit unit18 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 17:
                            dVar5 = (d) zk5VarB.l(emvVar, 17, d.a.INSTANCE);
                            i2 = 131072;
                            i5 |= i2;
                            Unit unit19 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 18:
                            d27 = (Double) zk5VarB.l(emvVar, 18, ql9.a);
                            i2 = 262144;
                            i5 |= i2;
                            Unit unit110 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 19:
                            d26 = (Double) zk5VarB.l(emvVar, 19, ql9.a);
                            i2 = 524288;
                            i5 |= i2;
                            Unit unit111 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 20:
                            fVar3 = (f) zk5VarB.l(emvVar, 20, (egh) xvhVarArr[20].getValue());
                            i2 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            i5 |= i2;
                            Unit unit112 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 21:
                            d19 = (Double) zk5VarB.l(emvVar, 21, ql9.a);
                            i5 |= 2097152;
                            Unit unit20 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 22:
                            cVar3 = (c) zk5VarB.l(emvVar, 22, (egh) xvhVarArr[22].getValue());
                            i5 |= 4194304;
                            Unit unit21 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 23:
                            num10 = (Integer) zk5VarB.l(emvVar, 23, sug.a);
                            i2 = 8388608;
                            i5 |= i2;
                            Unit unit113 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 24:
                            Long l7 = (Long) zk5VarB.l(emvVar, 24, ojj.a);
                            i5 |= 16777216;
                            Unit unit22 = Unit.a;
                            z = false;
                            l5 = l7;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            num11 = (Integer) zk5VarB.l(emvVar, 25, sug.a);
                            i3 = 33554432;
                            i5 |= i3;
                            Unit unit23 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            num9 = (Integer) zk5VarB.l(emvVar, 26, sug.a);
                            i3 = 67108864;
                            i5 |= i3;
                            Unit unit24 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            str26 = (String) zk5VarB.l(emvVar, 27, gdx.a);
                            i3 = 134217728;
                            i5 |= i3;
                            Unit unit25 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            bool3 = (Boolean) zk5VarB.l(emvVar, 28, ig3.a);
                            i3 = 268435456;
                            i5 |= i3;
                            Unit unit26 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            str20 = (String) zk5VarB.l(emvVar, 29, gdx.a);
                            i3 = 536870912;
                            i5 |= i3;
                            Unit unit27 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        case 30:
                            gVar2 = (g) zk5VarB.l(emvVar, 30, g.a.INSTANCE);
                            i3 = Pow2.MAX_POW2;
                            i5 |= i3;
                            Unit unit28 = Unit.a;
                            z = false;
                            z3 = z;
                            i4 = 4;
                            z2 = true;
                            break;
                        default:
                            lr6.g(iY);
                            return null;
                    }
                }
                i = i5;
                str = str19;
                d = d19;
                cVar = cVar3;
                l = l5;
                num = num9;
                bool = bool3;
                gVar = gVar2;
                str2 = str20;
                str3 = str21;
                d2 = d20;
                d3 = d21;
                d4 = d22;
                d5 = d23;
                d6 = d24;
                d7 = d25;
                dVar = dVar5;
                d8 = d26;
                fVar = fVar3;
                eVar = eVar3;
                dVar2 = dVar6;
                d9 = d27;
                num2 = num10;
                l2 = l6;
                str4 = str22;
                num3 = num11;
                str5 = str23;
                str6 = str24;
                str7 = str25;
                num4 = num12;
                str8 = str26;
                str9 = str27;
            }
            zk5VarB.a(emvVar);
            return new vi00(i, str4, l2, eVar, str5, str3, num4, str7, str6, str9, str, d2, d3, d4, d5, d6, d7, dVar2, dVar, d9, d8, fVar, d, cVar, num2, l, num3, num, str8, bool, str2, gVar, (pmv) null);
        }

        @Override // defpackage.egh
        public final emv getDescriptor() {
            return descriptor;
        }

        @Override // defpackage.egh
        public final void serialize(taa taaVar, vi00 vi00Var) {
            taaVar.getClass();
            vi00Var.getClass();
            emv emvVar = descriptor;
            bl5 bl5VarB = taaVar.b(emvVar);
            vi00.write$Self$AllTrails_infra_infra_network_model(vi00Var, bl5VarB, emvVar);
            bl5VarB.a(emvVar);
        }

        @Override // defpackage.zhe
        public /* bridge */ egh[] typeParametersSerializers() {
            return isg.f;
        }
    }

    static {
        f2i f2iVar = f2i.PUBLICATION;
        $childSerializers = new xvh[]{null, null, myh.a(f2iVar, new e3z((byte) 26)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2iVar, new e3z((byte) 27)), null, myh.a(f2iVar, new e3z((byte) 28)), null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ vi00(String str, Long l, e eVar, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, d dVar, d dVar2, Double d8, Double d9, f fVar, Double d10, c cVar, Integer num2, Long l2, Integer num3, Integer num4, String str8, Boolean bool, String str9, g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : eVar, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : d2, (i & 2048) != 0 ? null : d3, (i & 4096) != 0 ? null : d4, (i & 8192) != 0 ? null : d5, (i & 16384) != 0 ? null : d6, (i & 32768) != 0 ? null : d7, (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? null : dVar, (i & 131072) != 0 ? null : dVar2, (i & 262144) != 0 ? null : d8, (i & 524288) != 0 ? null : d9, (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? null : fVar, (i & 2097152) != 0 ? null : d10, (i & 4194304) != 0 ? null : cVar, (i & 8388608) != 0 ? null : num2, (i & 16777216) != 0 ? null : l2, (i & 33554432) != 0 ? null : num3, (i & 67108864) != 0 ? null : num4, (i & 134217728) != 0 ? null : str8, (i & 268435456) != 0 ? null : bool, (i & 536870912) != 0 ? null : str9, (i & Pow2.MAX_POW2) != 0 ? null : gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ egh _childSerializers$_anonymous_() {
        return e.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ egh _childSerializers$_anonymous_$0() {
        return f.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ egh _childSerializers$_anonymous_$1() {
        return c.INSTANCE.serializer();
    }

    public static /* synthetic */ vi00 copy$default(vi00 vi00Var, String str, Long l, e eVar, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, d dVar, d dVar2, Double d8, Double d9, f fVar, Double d10, c cVar, Integer num2, Long l2, Integer num3, Integer num4, String str8, Boolean bool, String str9, g gVar, int i, Object obj) {
        g gVar2;
        String str10;
        String str11 = (i & 1) != 0 ? vi00Var.objectId : str;
        Long l3 = (i & 2) != 0 ? vi00Var.id : l;
        e eVar2 = (i & 4) != 0 ? vi00Var.type : eVar;
        String str12 = (i & 8) != 0 ? vi00Var.name : str2;
        String str13 = (i & 16) != 0 ? vi00Var.slug : str3;
        Integer num5 = (i & 32) != 0 ? vi00Var.areaId : num;
        String str14 = (i & 64) != 0 ? vi00Var.areaName : str4;
        String str15 = (i & 128) != 0 ? vi00Var.cityName : str5;
        String str16 = (i & 256) != 0 ? vi00Var.stateName : str6;
        String str17 = (i & 512) != 0 ? vi00Var.countryName : str7;
        Double d11 = (i & 1024) != 0 ? vi00Var.durationMinutes : d2;
        Double d12 = (i & 2048) != 0 ? vi00Var.durationMinutesHiking : d3;
        Double d13 = (i & 4096) != 0 ? vi00Var.durationMinutesTrailRunning : d4;
        Double d14 = (i & 8192) != 0 ? vi00Var.durationMinutesMountainBiking : d5;
        String str18 = str11;
        Double d15 = (i & 16384) != 0 ? vi00Var.durationMinutesCycling : d6;
        Double d16 = (i & 32768) != 0 ? vi00Var.popularity : d7;
        d dVar3 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? vi00Var.geoLocation : dVar;
        d dVar4 = (i & 131072) != 0 ? vi00Var.clusterGeoLocation : dVar2;
        Double d17 = (i & 262144) != 0 ? vi00Var.lengthInMeters : d8;
        Double d18 = (i & 524288) != 0 ? vi00Var.elevationGainMeters : d9;
        f fVar2 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? vi00Var.routeType : fVar;
        Double d19 = (i & 2097152) != 0 ? vi00Var.avgRating : d10;
        c cVar2 = (i & 4194304) != 0 ? vi00Var.difficulty : cVar;
        Integer num6 = (i & 8388608) != 0 ? vi00Var.difficultyRating : num2;
        Long l4 = (i & 16777216) != 0 ? vi00Var.verifiedMapId : l2;
        Integer num7 = (i & 33554432) != 0 ? vi00Var.numReviews : num3;
        Integer num8 = (i & 67108864) != 0 ? vi00Var.numPhotos : num4;
        String str19 = (i & 134217728) != 0 ? vi00Var.profilePhotoUrl : str8;
        Boolean bool2 = (i & 268435456) != 0 ? vi00Var.isClosed : bool;
        String str20 = (i & 536870912) != 0 ? vi00Var.encodedPolyline : str9;
        if ((i & Pow2.MAX_POW2) != 0) {
            str10 = str20;
            gVar2 = vi00Var.ugcLabel;
        } else {
            gVar2 = gVar;
            str10 = str20;
        }
        return vi00Var.copy(str18, l3, eVar2, str12, str13, num5, str14, str15, str16, str17, d11, d12, d13, d14, d15, d16, dVar3, dVar4, d17, d18, fVar2, d19, cVar2, num6, l4, num7, num8, str19, bool2, str10, gVar2);
    }

    public static final /* synthetic */ void write$Self$AllTrails_infra_infra_network_model(vi00 self, bl5 output, emv serialDesc) {
        xvh[] xvhVarArr = $childSerializers;
        if (output.e(serialDesc) || self.objectId != null) {
            output.q(serialDesc, 0, gdx.a, self.objectId);
        }
        if (output.e(serialDesc) || self.id != null) {
            output.q(serialDesc, 1, ojj.a, self.id);
        }
        if (output.e(serialDesc) || self.type != null) {
            output.q(serialDesc, 2, (egh) xvhVarArr[2].getValue(), self.type);
        }
        if (output.e(serialDesc) || self.name != null) {
            output.q(serialDesc, 3, gdx.a, self.name);
        }
        if (output.e(serialDesc) || self.slug != null) {
            output.q(serialDesc, 4, gdx.a, self.slug);
        }
        if (output.e(serialDesc) || self.areaId != null) {
            output.q(serialDesc, 5, sug.a, self.areaId);
        }
        if (output.e(serialDesc) || self.areaName != null) {
            output.q(serialDesc, 6, gdx.a, self.areaName);
        }
        if (output.e(serialDesc) || self.cityName != null) {
            output.q(serialDesc, 7, gdx.a, self.cityName);
        }
        if (output.e(serialDesc) || self.stateName != null) {
            output.q(serialDesc, 8, gdx.a, self.stateName);
        }
        if (output.e(serialDesc) || self.countryName != null) {
            output.q(serialDesc, 9, gdx.a, self.countryName);
        }
        if (output.e(serialDesc) || self.durationMinutes != null) {
            output.q(serialDesc, 10, ql9.a, self.durationMinutes);
        }
        if (output.e(serialDesc) || self.durationMinutesHiking != null) {
            output.q(serialDesc, 11, ql9.a, self.durationMinutesHiking);
        }
        if (output.e(serialDesc) || self.durationMinutesTrailRunning != null) {
            output.q(serialDesc, 12, ql9.a, self.durationMinutesTrailRunning);
        }
        if (output.e(serialDesc) || self.durationMinutesMountainBiking != null) {
            output.q(serialDesc, 13, ql9.a, self.durationMinutesMountainBiking);
        }
        if (output.e(serialDesc) || self.durationMinutesCycling != null) {
            output.q(serialDesc, 14, ql9.a, self.durationMinutesCycling);
        }
        if (output.e(serialDesc) || self.popularity != null) {
            output.q(serialDesc, 15, ql9.a, self.popularity);
        }
        if (output.e(serialDesc) || self.geoLocation != null) {
            output.q(serialDesc, 16, d.a.INSTANCE, self.geoLocation);
        }
        if (output.e(serialDesc) || self.clusterGeoLocation != null) {
            output.q(serialDesc, 17, d.a.INSTANCE, self.clusterGeoLocation);
        }
        if (output.e(serialDesc) || self.lengthInMeters != null) {
            output.q(serialDesc, 18, ql9.a, self.lengthInMeters);
        }
        if (output.e(serialDesc) || self.elevationGainMeters != null) {
            output.q(serialDesc, 19, ql9.a, self.elevationGainMeters);
        }
        if (output.e(serialDesc) || self.routeType != null) {
            output.q(serialDesc, 20, (egh) xvhVarArr[20].getValue(), self.routeType);
        }
        if (output.e(serialDesc) || self.avgRating != null) {
            output.q(serialDesc, 21, ql9.a, self.avgRating);
        }
        if (output.e(serialDesc) || self.difficulty != null) {
            output.q(serialDesc, 22, (egh) xvhVarArr[22].getValue(), self.difficulty);
        }
        if (output.e(serialDesc) || self.difficultyRating != null) {
            output.q(serialDesc, 23, sug.a, self.difficultyRating);
        }
        if (output.e(serialDesc) || self.verifiedMapId != null) {
            output.q(serialDesc, 24, ojj.a, self.verifiedMapId);
        }
        if (output.e(serialDesc) || self.numReviews != null) {
            output.q(serialDesc, 25, sug.a, self.numReviews);
        }
        if (output.e(serialDesc) || self.numPhotos != null) {
            output.q(serialDesc, 26, sug.a, self.numPhotos);
        }
        if (output.e(serialDesc) || self.profilePhotoUrl != null) {
            output.q(serialDesc, 27, gdx.a, self.profilePhotoUrl);
        }
        if (output.e(serialDesc) || self.isClosed != null) {
            output.q(serialDesc, 28, ig3.a, self.isClosed);
        }
        if (output.e(serialDesc) || self.encodedPolyline != null) {
            output.q(serialDesc, 29, gdx.a, self.encodedPolyline);
        }
        if (!output.e(serialDesc) && self.ugcLabel == null) {
            return;
        }
        output.q(serialDesc, 30, g.a.INSTANCE, self.ugcLabel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getObjectId() {
        return this.objectId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCountryName() {
        return this.countryName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getDurationMinutes() {
        return this.durationMinutes;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getDurationMinutesHiking() {
        return this.durationMinutesHiking;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getDurationMinutesTrailRunning() {
        return this.durationMinutesTrailRunning;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getDurationMinutesMountainBiking() {
        return this.durationMinutesMountainBiking;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getDurationMinutesCycling() {
        return this.durationMinutesCycling;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getPopularity() {
        return this.popularity;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final d getGeoLocation() {
        return this.geoLocation;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final d getClusterGeoLocation() {
        return this.clusterGeoLocation;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Double getLengthInMeters() {
        return this.lengthInMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getElevationGainMeters() {
        return this.elevationGainMeters;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final f getRouteType() {
        return this.routeType;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Double getAvgRating() {
        return this.avgRating;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final c getDifficulty() {
        return this.difficulty;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getDifficultyRating() {
        return this.difficultyRating;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Long getVerifiedMapId() {
        return this.verifiedMapId;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getNumReviews() {
        return this.numReviews;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Integer getNumPhotos() {
        return this.numPhotos;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsClosed() {
        return this.isClosed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final e getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getEncodedPolyline() {
        return this.encodedPolyline;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final g getUgcLabel() {
        return this.ugcLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getAreaId() {
        return this.areaId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAreaName() {
        return this.areaName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStateName() {
        return this.stateName;
    }

    public final vi00 copy(String objectId, Long id, e type, String name, String slug, Integer areaId, String areaName, String cityName, String stateName, String countryName, Double durationMinutes, Double durationMinutesHiking, Double durationMinutesTrailRunning, Double durationMinutesMountainBiking, Double durationMinutesCycling, Double popularity, d geoLocation, d clusterGeoLocation, Double lengthInMeters, Double elevationGainMeters, f routeType, Double avgRating, c difficulty, Integer difficultyRating, Long verifiedMapId, Integer numReviews, Integer numPhotos, String profilePhotoUrl, Boolean isClosed, String encodedPolyline, g ugcLabel) {
        return new vi00(objectId, id, type, name, slug, areaId, areaName, cityName, stateName, countryName, durationMinutes, durationMinutesHiking, durationMinutesTrailRunning, durationMinutesMountainBiking, durationMinutesCycling, popularity, geoLocation, clusterGeoLocation, lengthInMeters, elevationGainMeters, routeType, avgRating, difficulty, difficultyRating, verifiedMapId, numReviews, numPhotos, profilePhotoUrl, isClosed, encodedPolyline, ugcLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vi00)) {
            return false;
        }
        vi00 vi00Var = (vi00) other;
        return Intrinsics.f(this.objectId, vi00Var.objectId) && Intrinsics.f(this.id, vi00Var.id) && this.type == vi00Var.type && Intrinsics.f(this.name, vi00Var.name) && Intrinsics.f(this.slug, vi00Var.slug) && Intrinsics.f(this.areaId, vi00Var.areaId) && Intrinsics.f(this.areaName, vi00Var.areaName) && Intrinsics.f(this.cityName, vi00Var.cityName) && Intrinsics.f(this.stateName, vi00Var.stateName) && Intrinsics.f(this.countryName, vi00Var.countryName) && Intrinsics.f(this.durationMinutes, vi00Var.durationMinutes) && Intrinsics.f(this.durationMinutesHiking, vi00Var.durationMinutesHiking) && Intrinsics.f(this.durationMinutesTrailRunning, vi00Var.durationMinutesTrailRunning) && Intrinsics.f(this.durationMinutesMountainBiking, vi00Var.durationMinutesMountainBiking) && Intrinsics.f(this.durationMinutesCycling, vi00Var.durationMinutesCycling) && Intrinsics.f(this.popularity, vi00Var.popularity) && Intrinsics.f(this.geoLocation, vi00Var.geoLocation) && Intrinsics.f(this.clusterGeoLocation, vi00Var.clusterGeoLocation) && Intrinsics.f(this.lengthInMeters, vi00Var.lengthInMeters) && Intrinsics.f(this.elevationGainMeters, vi00Var.elevationGainMeters) && this.routeType == vi00Var.routeType && Intrinsics.f(this.avgRating, vi00Var.avgRating) && this.difficulty == vi00Var.difficulty && Intrinsics.f(this.difficultyRating, vi00Var.difficultyRating) && Intrinsics.f(this.verifiedMapId, vi00Var.verifiedMapId) && Intrinsics.f(this.numReviews, vi00Var.numReviews) && Intrinsics.f(this.numPhotos, vi00Var.numPhotos) && Intrinsics.f(this.profilePhotoUrl, vi00Var.profilePhotoUrl) && Intrinsics.f(this.isClosed, vi00Var.isClosed) && Intrinsics.f(this.encodedPolyline, vi00Var.encodedPolyline) && Intrinsics.f(this.ugcLabel, vi00Var.ugcLabel);
    }

    public final Integer getAreaId() {
        return this.areaId;
    }

    public final String getAreaName() {
        return this.areaName;
    }

    public final Double getAvgRating() {
        return this.avgRating;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final d getClusterGeoLocation() {
        return this.clusterGeoLocation;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final c getDifficulty() {
        return this.difficulty;
    }

    public final Integer getDifficultyRating() {
        return this.difficultyRating;
    }

    public final Double getDurationMinutes() {
        return this.durationMinutes;
    }

    public final Double getDurationMinutesCycling() {
        return this.durationMinutesCycling;
    }

    public final Double getDurationMinutesHiking() {
        return this.durationMinutesHiking;
    }

    public final Double getDurationMinutesMountainBiking() {
        return this.durationMinutesMountainBiking;
    }

    public final Double getDurationMinutesTrailRunning() {
        return this.durationMinutesTrailRunning;
    }

    public final Double getElevationGainMeters() {
        return this.elevationGainMeters;
    }

    public final String getEncodedPolyline() {
        return this.encodedPolyline;
    }

    public final d getGeoLocation() {
        return this.geoLocation;
    }

    public final Long getId() {
        return this.id;
    }

    public final Double getLengthInMeters() {
        return this.lengthInMeters;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNumPhotos() {
        return this.numPhotos;
    }

    public final Integer getNumReviews() {
        return this.numReviews;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final Double getPopularity() {
        return this.popularity;
    }

    public final String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public final f getRouteType() {
        return this.routeType;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getStateName() {
        return this.stateName;
    }

    public final e getType() {
        return this.type;
    }

    public final g getUgcLabel() {
        return this.ugcLabel;
    }

    public final Long getVerifiedMapId() {
        return this.verifiedMapId;
    }

    public int hashCode() {
        String str = this.objectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.id;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        e eVar = this.type;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slug;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.areaId;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.areaName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cityName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stateName;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.countryName;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d2 = this.durationMinutes;
        int iHashCode11 = (iHashCode10 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.durationMinutesHiking;
        int iHashCode12 = (iHashCode11 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.durationMinutesTrailRunning;
        int iHashCode13 = (iHashCode12 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.durationMinutesMountainBiking;
        int iHashCode14 = (iHashCode13 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.durationMinutesCycling;
        int iHashCode15 = (iHashCode14 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.popularity;
        int iHashCode16 = (iHashCode15 + (d7 == null ? 0 : d7.hashCode())) * 31;
        d dVar = this.geoLocation;
        int iHashCode17 = (iHashCode16 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        d dVar2 = this.clusterGeoLocation;
        int iHashCode18 = (iHashCode17 + (dVar2 == null ? 0 : dVar2.hashCode())) * 31;
        Double d8 = this.lengthInMeters;
        int iHashCode19 = (iHashCode18 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.elevationGainMeters;
        int iHashCode20 = (iHashCode19 + (d9 == null ? 0 : d9.hashCode())) * 31;
        f fVar = this.routeType;
        int iHashCode21 = (iHashCode20 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Double d10 = this.avgRating;
        int iHashCode22 = (iHashCode21 + (d10 == null ? 0 : d10.hashCode())) * 31;
        c cVar = this.difficulty;
        int iHashCode23 = (iHashCode22 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Integer num2 = this.difficultyRating;
        int iHashCode24 = (iHashCode23 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.verifiedMapId;
        int iHashCode25 = (iHashCode24 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num3 = this.numReviews;
        int iHashCode26 = (iHashCode25 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.numPhotos;
        int iHashCode27 = (iHashCode26 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str8 = this.profilePhotoUrl;
        int iHashCode28 = (iHashCode27 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.isClosed;
        int iHashCode29 = (iHashCode28 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.encodedPolyline;
        int iHashCode30 = (iHashCode29 + (str9 == null ? 0 : str9.hashCode())) * 31;
        g gVar = this.ugcLabel;
        return iHashCode30 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final Boolean isClosed() {
        return this.isClosed;
    }

    public String toString() {
        String str = this.objectId;
        Long l = this.id;
        e eVar = this.type;
        String str2 = this.name;
        String str3 = this.slug;
        Integer num = this.areaId;
        String str4 = this.areaName;
        String str5 = this.cityName;
        String str6 = this.stateName;
        String str7 = this.countryName;
        Double d2 = this.durationMinutes;
        Double d3 = this.durationMinutesHiking;
        Double d4 = this.durationMinutesTrailRunning;
        Double d5 = this.durationMinutesMountainBiking;
        Double d6 = this.durationMinutesCycling;
        Double d7 = this.popularity;
        d dVar = this.geoLocation;
        d dVar2 = this.clusterGeoLocation;
        Double d8 = this.lengthInMeters;
        Double d9 = this.elevationGainMeters;
        f fVar = this.routeType;
        Double d10 = this.avgRating;
        c cVar = this.difficulty;
        Integer num2 = this.difficultyRating;
        Long l2 = this.verifiedMapId;
        Integer num3 = this.numReviews;
        Integer num4 = this.numPhotos;
        String str8 = this.profilePhotoUrl;
        Boolean bool = this.isClosed;
        String str9 = this.encodedPolyline;
        g gVar = this.ugcLabel;
        StringBuilder sbH = hza.h("TrailResultApiModel(objectId=", str, ", id=", l, ", type=");
        sbH.append(eVar);
        sbH.append(", name=");
        sbH.append(str2);
        sbH.append(", slug=");
        h18.u(sbH, str3, ", areaId=", num, ", areaName=");
        rr4.B(sbH, str4, ", cityName=", str5, ", stateName=");
        rr4.B(sbH, str6, ", countryName=", str7, ", durationMinutes=");
        phd.n(sbH, d2, ", durationMinutesHiking=", d3, ", durationMinutesTrailRunning=");
        phd.n(sbH, d4, ", durationMinutesMountainBiking=", d5, ", durationMinutesCycling=");
        phd.n(sbH, d6, ", popularity=", d7, ", geoLocation=");
        sbH.append(dVar);
        sbH.append(", clusterGeoLocation=");
        sbH.append(dVar2);
        sbH.append(", lengthInMeters=");
        phd.n(sbH, d8, ", elevationGainMeters=", d9, ", routeType=");
        sbH.append(fVar);
        sbH.append(", avgRating=");
        sbH.append(d10);
        sbH.append(", difficulty=");
        sbH.append(cVar);
        sbH.append(", difficultyRating=");
        sbH.append(num2);
        sbH.append(", verifiedMapId=");
        sbH.append(l2);
        sbH.append(", numReviews=");
        sbH.append(num3);
        sbH.append(", numPhotos=");
        h18.r(sbH, num4, ", profilePhotoUrl=", str8, ", isClosed=");
        phd.m(sbH, bool, ", encodedPolyline=", str9, ", ugcLabel=");
        sbH.append(gVar);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ vi00(int i, String str, Long l, e eVar, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, d dVar, d dVar2, Double d8, Double d9, f fVar, Double d10, c cVar, Integer num2, Long l2, Integer num3, Integer num4, String str8, Boolean bool, String str9, g gVar, pmv pmvVar) {
        if ((i & 1) == 0) {
            this.objectId = null;
        } else {
            this.objectId = str;
        }
        if ((i & 2) == 0) {
            this.id = null;
        } else {
            this.id = l;
        }
        if ((i & 4) == 0) {
            this.type = null;
        } else {
            this.type = eVar;
        }
        if ((i & 8) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i & 16) == 0) {
            this.slug = null;
        } else {
            this.slug = str3;
        }
        if ((i & 32) == 0) {
            this.areaId = null;
        } else {
            this.areaId = num;
        }
        if ((i & 64) == 0) {
            this.areaName = null;
        } else {
            this.areaName = str4;
        }
        if ((i & 128) == 0) {
            this.cityName = null;
        } else {
            this.cityName = str5;
        }
        if ((i & 256) == 0) {
            this.stateName = null;
        } else {
            this.stateName = str6;
        }
        if ((i & 512) == 0) {
            this.countryName = null;
        } else {
            this.countryName = str7;
        }
        if ((i & 1024) == 0) {
            this.durationMinutes = null;
        } else {
            this.durationMinutes = d2;
        }
        if ((i & 2048) == 0) {
            this.durationMinutesHiking = null;
        } else {
            this.durationMinutesHiking = d3;
        }
        if ((i & 4096) == 0) {
            this.durationMinutesTrailRunning = null;
        } else {
            this.durationMinutesTrailRunning = d4;
        }
        if ((i & 8192) == 0) {
            this.durationMinutesMountainBiking = null;
        } else {
            this.durationMinutesMountainBiking = d5;
        }
        if ((i & 16384) == 0) {
            this.durationMinutesCycling = null;
        } else {
            this.durationMinutesCycling = d6;
        }
        if ((32768 & i) == 0) {
            this.popularity = null;
        } else {
            this.popularity = d7;
        }
        if ((65536 & i) == 0) {
            this.geoLocation = null;
        } else {
            this.geoLocation = dVar;
        }
        if ((131072 & i) == 0) {
            this.clusterGeoLocation = null;
        } else {
            this.clusterGeoLocation = dVar2;
        }
        if ((262144 & i) == 0) {
            this.lengthInMeters = null;
        } else {
            this.lengthInMeters = d8;
        }
        if ((524288 & i) == 0) {
            this.elevationGainMeters = null;
        } else {
            this.elevationGainMeters = d9;
        }
        if ((1048576 & i) == 0) {
            this.routeType = null;
        } else {
            this.routeType = fVar;
        }
        if ((2097152 & i) == 0) {
            this.avgRating = null;
        } else {
            this.avgRating = d10;
        }
        if ((4194304 & i) == 0) {
            this.difficulty = null;
        } else {
            this.difficulty = cVar;
        }
        if ((8388608 & i) == 0) {
            this.difficultyRating = null;
        } else {
            this.difficultyRating = num2;
        }
        if ((16777216 & i) == 0) {
            this.verifiedMapId = null;
        } else {
            this.verifiedMapId = l2;
        }
        if ((33554432 & i) == 0) {
            this.numReviews = null;
        } else {
            this.numReviews = num3;
        }
        if ((67108864 & i) == 0) {
            this.numPhotos = null;
        } else {
            this.numPhotos = num4;
        }
        if ((134217728 & i) == 0) {
            this.profilePhotoUrl = null;
        } else {
            this.profilePhotoUrl = str8;
        }
        if ((268435456 & i) == 0) {
            this.isClosed = null;
        } else {
            this.isClosed = bool;
        }
        if ((536870912 & i) == 0) {
            this.encodedPolyline = null;
        } else {
            this.encodedPolyline = str9;
        }
        if ((i & Pow2.MAX_POW2) == 0) {
            this.ugcLabel = null;
        } else {
            this.ugcLabel = gVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lvi00$c;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Easy", "Moderate", "Hard", "Strenuous", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public enum c {
        Easy,
        Moderate,
        Hard,
        Strenuous;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new e3z(29));

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ egh _init_$_anonymous_() {
            return nie.v("com.alltrails.model.trail.response.TrailResultApiModel.Difficulty", values(), new String[]{"easy", "moderate", "hard", "strenuous"}, new Annotation[][]{null, null, null, null});
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: vi00$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ egh get$cachedSerializer() {
                return (egh) c.$cachedSerializer$delegate.getValue();
            }

            public final egh serializer() {
                return get$cachedSerializer();
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*+B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J(\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010\u0016¨\u0006,"}, d2 = {"Lvi00$d;", "", "", "lat", "lng", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Double;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$AllTrails_infra_infra_network_model", "(Lvi00$d;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/Double;", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lvi00$d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getLat", "getLat$annotations", "()V", "getLng", "getLng$annotations", "Companion", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class d {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Double lat;
        private final Double lng;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final /* synthetic */ class a implements zhe {
            public static final a INSTANCE;
            private static final emv descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                qjq qjqVar = new qjq("com.alltrails.model.trail.response.TrailResultApiModel.GeoLocation", aVar, 2);
                qjqVar.k("lat", true);
                qjqVar.k("lng", true);
                descriptor = qjqVar;
            }

            private a() {
            }

            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                ql9 ql9Var = ql9.a;
                return new egh[]{cn3.V(ql9Var), cn3.V(ql9Var)};
            }

            @Override // defpackage.egh
            public final d deserialize(xh8 xh8Var) {
                Double d;
                int i;
                Double d2;
                xh8Var.getClass();
                emv emvVar = descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                pmv pmvVar = null;
                if (zk5VarB instanceof q78) {
                    ql9 ql9Var = ql9.a;
                    ut3 ut3Var = (ut3) zk5VarB;
                    d2 = (Double) ut3Var.l(emvVar, 0, ql9Var);
                    d = (Double) ut3Var.l(emvVar, 1, ql9Var);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    d = null;
                    Double d3 = null;
                    while (z) {
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z = false;
                        } else if (iY == 0) {
                            d3 = (Double) zk5VarB.l(emvVar, 0, ql9.a);
                            i2 |= 1;
                        } else {
                            if (iY != 1) {
                                lr6.g(iY);
                                return null;
                            }
                            d = (Double) zk5VarB.l(emvVar, 1, ql9.a);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    d2 = d3;
                }
                zk5VarB.a(emvVar);
                return new d(i, d2, d, pmvVar);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, d dVar) {
                taaVar.getClass();
                dVar.getClass();
                emv emvVar = descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                d.write$Self$AllTrails_infra_infra_network_model(dVar, bl5VarB, emvVar);
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public /* bridge */ egh[] typeParametersSerializers() {
                return isg.f;
            }
        }

        public /* synthetic */ d(int i, Double d, Double d2, pmv pmvVar) {
            if ((i & 1) == 0) {
                this.lat = null;
            } else {
                this.lat = d;
            }
            if ((i & 2) == 0) {
                this.lng = null;
            } else {
                this.lng = d2;
            }
        }

        public static /* synthetic */ d copy$default(d dVar, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = dVar.lat;
            }
            if ((i & 2) != 0) {
                d2 = dVar.lng;
            }
            return dVar.copy(d, d2);
        }

        public static final /* synthetic */ void write$Self$AllTrails_infra_infra_network_model(d self, bl5 output, emv serialDesc) {
            if (output.e(serialDesc) || self.lat != null) {
                output.q(serialDesc, 0, ql9.a, self.lat);
            }
            if (!output.e(serialDesc) && self.lng == null) {
                return;
            }
            output.q(serialDesc, 1, ql9.a, self.lng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Double getLat() {
            return this.lat;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getLng() {
            return this.lng;
        }

        public final d copy(Double lat, Double lng) {
            return new d(lat, lng);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return Intrinsics.f(this.lat, dVar.lat) && Intrinsics.f(this.lng, dVar.lng);
        }

        public final Double getLat() {
            return this.lat;
        }

        public final Double getLng() {
            return this.lng;
        }

        public int hashCode() {
            Double d = this.lat;
            int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
            Double d2 = this.lng;
            return iHashCode + (d2 != null ? d2.hashCode() : 0);
        }

        public String toString() {
            return "GeoLocation(lat=" + this.lat + ", lng=" + this.lng + ")";
        }

        /* JADX INFO: renamed from: vi00$d$b, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return a.INSTANCE;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void getLat$annotations() {
        }

        public static /* synthetic */ void getLng$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d() {
            this((Double) null, (Double) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public d(Double d, Double d2) {
            this.lat = d;
            this.lng = d2;
        }

        public /* synthetic */ d(Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lvi00$e;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Trail", "Area", "Poi", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public enum e {
        Trail,
        Area,
        Poi;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new wi00(0));

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ egh _init_$_anonymous_() {
            return nie.v("com.alltrails.model.trail.response.TrailResultApiModel.RecordType", values(), new String[]{"trail", "area", StandardPoi.FEATURESET_ID}, new Annotation[][]{null, null, null});
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: vi00$e$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ egh get$cachedSerializer() {
                return (egh) e.$cachedSerializer$delegate.getValue();
            }

            public final egh serializer() {
                return get$cachedSerializer();
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lvi00$f;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "OutAndBack", "Loop", "PointToPoint", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public enum f {
        OutAndBack,
        Loop,
        PointToPoint;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new wi00(1));

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ egh _init_$_anonymous_() {
            return nie.v("com.alltrails.model.trail.response.TrailResultApiModel.RouteType", values(), new String[]{"O", "L", "P"}, new Annotation[][]{null, null, null});
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: vi00$f$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ egh get$cachedSerializer() {
                return (egh) f.$cachedSerializer$delegate.getValue();
            }

            public final egh serializer() {
                return get$cachedSerializer();
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,-B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ.\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0018R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u001a¨\u0006."}, d2 = {"Lvi00$g;", "", "", "displayName", "", "", "userIds", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lpmv;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lpmv;)V", "self", "Lbl5;", "output", "Lemv;", "serialDesc", "", "write$Self$AllTrails_infra_infra_network_model", "(Lvi00$g;Lbl5;Lemv;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lvi00$g;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "getDisplayName$annotations", "()V", "Ljava/util/List;", "getUserIds", "getUserIds$annotations", "Companion", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class g {
        private final String displayName;
        private final List<Long> userIds;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final xvh[] $childSerializers = {null, myh.a(f2i.PUBLICATION, new wi00(2))};

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final /* synthetic */ class a implements zhe {
            public static final a INSTANCE;
            private static final emv descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                qjq qjqVar = new qjq("com.alltrails.model.trail.response.TrailResultApiModel.UgcLabel", aVar, 2);
                qjqVar.k("display_name", true);
                qjqVar.k("user_ids", true);
                descriptor = qjqVar;
            }

            private a() {
            }

            @Override // defpackage.zhe
            public final egh[] childSerializers() {
                return new egh[]{cn3.V(gdx.a), cn3.V((egh) g.$childSerializers[1].getValue())};
            }

            @Override // defpackage.egh
            public final g deserialize(xh8 xh8Var) {
                List list;
                String str;
                int i;
                xh8Var.getClass();
                emv emvVar = descriptor;
                zk5 zk5VarB = xh8Var.b(emvVar);
                xvh[] xvhVarArr = g.$childSerializers;
                pmv pmvVar = null;
                if (zk5VarB instanceof q78) {
                    ut3 ut3Var = (ut3) zk5VarB;
                    str = (String) ut3Var.l(emvVar, 0, gdx.a);
                    list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    List list2 = null;
                    String str2 = null;
                    while (z) {
                        int iY = zk5VarB.y(emvVar);
                        if (iY == -1) {
                            z = false;
                        } else if (iY == 0) {
                            str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                            i2 |= 1;
                        } else {
                            if (iY != 1) {
                                lr6.g(iY);
                                return null;
                            }
                            list2 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                            i2 |= 2;
                        }
                    }
                    list = list2;
                    str = str2;
                    i = i2;
                }
                zk5VarB.a(emvVar);
                return new g(i, str, list, pmvVar);
            }

            @Override // defpackage.egh
            public final emv getDescriptor() {
                return descriptor;
            }

            @Override // defpackage.egh
            public final void serialize(taa taaVar, g gVar) {
                taaVar.getClass();
                gVar.getClass();
                emv emvVar = descriptor;
                bl5 bl5VarB = taaVar.b(emvVar);
                g.write$Self$AllTrails_infra_infra_network_model(gVar, bl5VarB, emvVar);
                bl5VarB.a(emvVar);
            }

            @Override // defpackage.zhe
            public /* bridge */ egh[] typeParametersSerializers() {
                return isg.f;
            }
        }

        public /* synthetic */ g(int i, String str, List list, pmv pmvVar) {
            if ((i & 1) == 0) {
                this.displayName = null;
            } else {
                this.displayName = str;
            }
            if ((i & 2) == 0) {
                this.userIds = null;
            } else {
                this.userIds = list;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ egh _childSerializers$_anonymous_() {
            return new a52(ojj.a, (byte) 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ g copy$default(g gVar, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gVar.displayName;
            }
            if ((i & 2) != 0) {
                list = gVar.userIds;
            }
            return gVar.copy(str, list);
        }

        public static final /* synthetic */ void write$Self$AllTrails_infra_infra_network_model(g self, bl5 output, emv serialDesc) {
            xvh[] xvhVarArr = $childSerializers;
            if (output.e(serialDesc) || self.displayName != null) {
                output.q(serialDesc, 0, gdx.a, self.displayName);
            }
            if (!output.e(serialDesc) && self.userIds == null) {
                return;
            }
            output.q(serialDesc, 1, (egh) xvhVarArr[1].getValue(), self.userIds);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        public final List<Long> component2() {
            return this.userIds;
        }

        public final g copy(String displayName, List<Long> userIds) {
            return new g(displayName, userIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof g)) {
                return false;
            }
            g gVar = (g) other;
            return Intrinsics.f(this.displayName, gVar.displayName) && Intrinsics.f(this.userIds, gVar.userIds);
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final List<Long> getUserIds() {
            return this.userIds;
        }

        public int hashCode() {
            String str = this.displayName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Long> list = this.userIds;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return coi.h("UgcLabel(displayName=", this.displayName, ", userIds=", this.userIds, ")");
        }

        /* JADX INFO: renamed from: vi00$g$b, reason: from kotlin metadata */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final egh serializer() {
                return a.INSTANCE;
            }

            private Companion() {
            }
        }

        public static /* synthetic */ void getDisplayName$annotations() {
        }

        public static /* synthetic */ void getUserIds$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g() {
            this((String) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public g(String str, List<Long> list) {
            this.displayName = str;
            this.userIds = list;
        }

        public /* synthetic */ g(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
        }
    }

    public vi00(String str, Long l, e eVar, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, d dVar, d dVar2, Double d8, Double d9, f fVar, Double d10, c cVar, Integer num2, Long l2, Integer num3, Integer num4, String str8, Boolean bool, String str9, g gVar) {
        this.objectId = str;
        this.id = l;
        this.type = eVar;
        this.name = str2;
        this.slug = str3;
        this.areaId = num;
        this.areaName = str4;
        this.cityName = str5;
        this.stateName = str6;
        this.countryName = str7;
        this.durationMinutes = d2;
        this.durationMinutesHiking = d3;
        this.durationMinutesTrailRunning = d4;
        this.durationMinutesMountainBiking = d5;
        this.durationMinutesCycling = d6;
        this.popularity = d7;
        this.geoLocation = dVar;
        this.clusterGeoLocation = dVar2;
        this.lengthInMeters = d8;
        this.elevationGainMeters = d9;
        this.routeType = fVar;
        this.avgRating = d10;
        this.difficulty = cVar;
        this.difficultyRating = num2;
        this.verifiedMapId = l2;
        this.numReviews = num3;
        this.numPhotos = num4;
        this.profilePhotoUrl = str8;
        this.isClosed = bool;
        this.encodedPolyline = str9;
        this.ugcLabel = gVar;
    }

    /* JADX INFO: renamed from: vi00$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final egh serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void getAreaId$annotations() {
    }

    public static /* synthetic */ void getAreaName$annotations() {
    }

    public static /* synthetic */ void getAvgRating$annotations() {
    }

    public static /* synthetic */ void getCityName$annotations() {
    }

    public static /* synthetic */ void getClusterGeoLocation$annotations() {
    }

    public static /* synthetic */ void getCountryName$annotations() {
    }

    public static /* synthetic */ void getDifficulty$annotations() {
    }

    public static /* synthetic */ void getDifficultyRating$annotations() {
    }

    public static /* synthetic */ void getDurationMinutes$annotations() {
    }

    public static /* synthetic */ void getDurationMinutesCycling$annotations() {
    }

    public static /* synthetic */ void getDurationMinutesHiking$annotations() {
    }

    public static /* synthetic */ void getDurationMinutesMountainBiking$annotations() {
    }

    public static /* synthetic */ void getDurationMinutesTrailRunning$annotations() {
    }

    public static /* synthetic */ void getElevationGainMeters$annotations() {
    }

    public static /* synthetic */ void getEncodedPolyline$annotations() {
    }

    public static /* synthetic */ void getGeoLocation$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getLengthInMeters$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getNumPhotos$annotations() {
    }

    public static /* synthetic */ void getNumReviews$annotations() {
    }

    public static /* synthetic */ void getObjectId$annotations() {
    }

    public static /* synthetic */ void getPopularity$annotations() {
    }

    public static /* synthetic */ void getProfilePhotoUrl$annotations() {
    }

    public static /* synthetic */ void getRouteType$annotations() {
    }

    public static /* synthetic */ void getSlug$annotations() {
    }

    public static /* synthetic */ void getStateName$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getUgcLabel$annotations() {
    }

    public static /* synthetic */ void getVerifiedMapId$annotations() {
    }

    public static /* synthetic */ void isClosed$annotations() {
    }

    public vi00() {
        this((String) null, (Long) null, (e) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Double) null, (Double) null, (Double) null, (Double) null, (Double) null, (Double) null, (d) null, (d) null, (Double) null, (Double) null, (f) null, (Double) null, (c) null, (Integer) null, (Long) null, (Integer) null, (Integer) null, (String) null, (Boolean) null, (String) null, (g) null, Integer.MAX_VALUE, (DefaultConstructorMarker) null);
    }
}
