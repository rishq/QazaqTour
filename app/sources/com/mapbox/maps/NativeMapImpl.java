package com.mapbox.maps;

import android.os.Handler;
import android.os.Looper;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import defpackage.b40;
import defpackage.ggz;
import defpackage.vke;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000à\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J,\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J$\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\"\u001a\u00020#2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'J,\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 JX\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u000202012\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\b\u00104\u001a\u0004\u0018\u000105J$\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u00107\u001a\u00020#2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\"\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001aJ\"\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020#J\"\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020?JE\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010I\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010K¢\u0006\u0002\u0010LJK\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020A0\u00192\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010Q\u001a\u00020A2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010I\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010K¢\u0006\u0002\u0010RJ$\u0010M\u001a\u00020A2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010Q\u001a\u00020A2\u0006\u0010S\u001a\u00020TJ7\u0010M\u001a\u00020A2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0002\u0010UJ\u0016\u0010V\u001a\u00020A2\u0006\u0010W\u001a\u00020K2\u0006\u0010X\u001a\u00020KJ1\u0010Y\u001a\u00020A2\u0006\u0010Z\u001a\u00020[2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0002\u0010\\J\u000e\u0010]\u001a\u00020C2\u0006\u0010^\u001a\u00020AJ\u000e\u0010_\u001a\u00020C2\u0006\u0010^\u001a\u00020AJ\u000e\u0010`\u001a\u00020a2\u0006\u0010Q\u001a\u00020AJ\u000e\u0010b\u001a\u00020a2\u0006\u0010^\u001a\u00020AJ\u000e\u0010c\u001a\u00020P2\u0006\u0010d\u001a\u00020KJ\u000e\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020KJ\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020P012\f\u0010i\u001a\b\u0012\u0004\u0012\u00020K01J\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020f0O2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020K0OJ\u0006\u0010k\u001a\u00020\u0013J\u0006\u0010l\u001a\u00020\u0013J\u000e\u0010m\u001a\u00020\u00132\u0006\u0010n\u001a\u00020oJ\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001a0OJ\u0006\u0010q\u001a\u00020rJ\u0006\u0010s\u001a\u00020tJ\u0006\u0010u\u001a\u00020vJ\f\u0010w\u001a\b\u0012\u0004\u0012\u00020x0OJ\u0015\u0010y\u001a\u0004\u0018\u00010G2\u0006\u0010z\u001a\u00020P¢\u0006\u0002\u0010{J!\u0010|\u001a\u00020\u00152\u0006\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001J+\u0010|\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001a2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u007f\u001a\u00020\u001a2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001J\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001J\n\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0007J\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001J\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001J\u0007\u0010\u008c\u0001\u001a\u00020\nJ\u000e\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010OJ\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\u0007\u0010\u0094\u0001\u001a\u00020AJ\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020\u001aJ\u0007\u0010\u0096\u0001\u001a\u00020\u001aJ\u001b\u0010\u0097\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#0\u00192\u0006\u0010\u001c\u001a\u00020\u001aJ\u0019\u0010\u0098\u0001\u001a\u00030\u0092\u00012\u0006\u0010\u001c\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\u000e\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010OJ\u001a\u0010\u009b\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\u000e\u0010\u009d\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u000101J\u0011\u0010\u009e\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\u001b\u0010\u009f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#0\u00192\u0006\u0010%\u001a\u00020\u001aJ\u0019\u0010 \u0001\u001a\u00030\u0092\u00012\u0006\u0010%\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\u000e\u0010¡\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010OJ\u0011\u0010¢\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u001aJ\b\u0010£\u0001\u001a\u00030¤\u0001J\u0007\u0010¥\u0001\u001a\u00020\u001aJ\u000e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0§\u0001J\u001b\u0010¨\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020?0\u00192\u0006\u0010>\u001a\u00020\u001aJ\u000f\u0010©\u0001\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u001aJ\u000f\u0010ª\u0001\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001aJ#\u0010«\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020CJ%\u0010¬\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\b\u0010\u00ad\u0001\u001a\u00030®\u0001J\u0007\u0010¯\u0001\u001a\u00020\nJ\u001b\u0010°\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u001c\u001a\u00020\u001aJ\u0007\u0010±\u0001\u001a\u00020\nJ\u0007\u0010²\u0001\u001a\u00020\nJ%\u0010³\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000f\u0010´\u0001\u001a\u00020K2\u0006\u0010g\u001a\u00020PJ\u001c\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020K012\r\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020P01Ja\u0010·\u0001\u001a\u00020\u00152\u0007\u0010¸\u0001\u001a\u00020\u001a2\b\u0010¹\u0001\u001a\u00030º\u00012\u0007\u0010»\u0001\u001a\u00020\u001a2\u0007\u0010¼\u0001\u001a\u00020\u001a2)\u0010½\u0001\u001a$\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#\u0018\u00010¾\u0001j\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#\u0018\u0001`¿\u00012\b\u0010\u0081\u0001\u001a\u00030À\u0001J#\u0010Á\u0001\u001a\u00020\u00152\u0007\u0010Z\u001a\u00030Â\u00012\u0007\u0010&\u001a\u00030Ã\u00012\b\u0010\u0081\u0001\u001a\u00030Ä\u0001J*\u0010Á\u0001\u001a\u00020\u00152\u0007\u0010Z\u001a\u00030Â\u00012\u000e\u0010Å\u0001\u001a\t\u0012\u0005\u0012\u00030Æ\u00010O2\b\u0010\u0081\u0001\u001a\u00030Ä\u0001J\"\u0010Ç\u0001\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001a2\u0007\u0010&\u001a\u00030È\u00012\b\u0010\u0081\u0001\u001a\u00030É\u0001J\u0007\u0010Ê\u0001\u001a\u00020\u0013J-\u0010Ë\u0001\u001a\u00020\u00152\u0006\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\t\u0010Ì\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J7\u0010Ë\u0001\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001a2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u007f\u001a\u00020\u001a2\t\u0010Ì\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J\u001d\u0010Î\u0001\u001a\u00020\u00132\b\u0010Ï\u0001\u001a\u00030Ð\u00012\b\u0010\u0081\u0001\u001a\u00030Í\u0001H\u0007J\u001b\u0010Ñ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010*\u001a\u00020\u001aJ\u001b\u0010Ò\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001aJ\u001b\u0010Ó\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u00109\u001a\u00020\u001aJ\u001b\u0010Ô\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001aJ\u001b\u0010Õ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010>\u001a\u00020\u001aJ\u0007\u0010Ö\u0001\u001a\u00020\u0013J\u0013\u0010×\u0001\u001a\u00020\u00132\b\u0010\u0081\u0001\u001a\u00030Í\u0001H\u0007J\u0019\u0010Ø\u0001\u001a\u00020\u00152\u0006\u0010}\u001a\u00020~2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J$\u0010Ø\u0001\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001a2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J\t\u0010Ù\u0001\u001a\u00020\u0013H\u0007J\u001d\u0010Ú\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\b\u0010Û\u0001\u001a\u00030Ü\u0001J\u000f\u0010Ý\u0001\u001a\u00020\u00132\u0006\u0010^\u001a\u00020AJ\u0011\u0010Ý\u0001\u001a\u00020\u00132\b\u0010Þ\u0001\u001a\u00030\u0085\u0001J\u0013\u0010ß\u0001\u001a\u00020\u00132\b\u0010à\u0001\u001a\u00030á\u0001H\u0007J\u0010\u0010â\u0001\u001a\u00020\u00132\u0007\u0010ã\u0001\u001a\u00020vJ\u0011\u0010ä\u0001\u001a\u00020\u00132\b\u0010å\u0001\u001a\u00030æ\u0001J\u001f\u0010ç\u0001\u001a\u00020\u00132\r\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020x0O2\u0007\u0010é\u0001\u001a\u00020\nJ+\u0010ê\u0001\u001a\u00020\u00152\u0006\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010ë\u0001\u001a\u00020#2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J5\u0010ê\u0001\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u001a2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u007f\u001a\u00020\u001a2\u0007\u0010ë\u0001\u001a\u00020#2\b\u0010\u0081\u0001\u001a\u00030Í\u0001J7\u0010ì\u0001\u001a\u00020\u00132\b\u0010Ï\u0001\u001a\u00030Ð\u00012\u0006\u0010}\u001a\u00020~2\u0007\u0010í\u0001\u001a\u00020#2\u0007\u0010ë\u0001\u001a\u00020#2\b\u0010\u0081\u0001\u001a\u00030Í\u0001H\u0007J\u0010\u0010î\u0001\u001a\u00020\u00132\u0007\u0010ï\u0001\u001a\u00020\nJ\u0011\u0010ð\u0001\u001a\u00020\u00132\b\u0010ñ\u0001\u001a\u00030ò\u0001J\u0011\u0010ó\u0001\u001a\u00020\u00132\b\u0010ô\u0001\u001a\u00030\u008b\u0001J\u0010\u0010õ\u0001\u001a\u00020\u00132\u0007\u0010ö\u0001\u001a\u00020\nJ\u0017\u0010÷\u0001\u001a\u00020\u00132\u000e\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010OJ\u0011\u0010ù\u0001\u001a\u00020\u00132\b\u0010ú\u0001\u001a\u00030\u0090\u0001J\u001b\u0010û\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\"\u001a\u00020#J$\u0010ü\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J5\u0010ý\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\b\u0010\u00ad\u0001\u001a\u00030®\u00012\u000e\u0010þ\u0001\u001a\t\u0012\u0005\u0012\u00030º\u000101J.\u0010ÿ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0007\u0010\u0080\u0002\u001a\u00020\u001a2\b\u0010\u0081\u0002\u001a\u00030\u0082\u0002J\u0010\u0010\u0083\u0002\u001a\u00020\u00132\u0007\u0010\u0084\u0002\u001a\u00020\u001aJ#\u0010\u0085\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#J,\u0010\u0086\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J-\u0010\u0087\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u009c\u0001\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J\u001c\u0010\u0088\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u0089\u0002\u001a\u00020#J\u001b\u0010\u008a\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\"\u001a\u00020#J$\u0010\u008b\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J#\u0010\u008c\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#J,\u0010\u008d\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J7\u0010\u008d\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u008e\u0002\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a2\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#H\u0007J\u001b\u0010\u008f\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\"\u001a\u00020#J$\u0010\u0090\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020#J\u0011\u0010\u0091\u0002\u001a\u00020\u00132\b\u0010\u0092\u0002\u001a\u00030¤\u0001J\u0010\u0010\u0093\u0002\u001a\u00020\u00132\u0007\u0010\u0094\u0002\u001a\u00020\u001aJ\u0013\u0010\u0095\u0002\u001a\u00020\u00132\n\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0097\u0002J\u0010\u0010\u0098\u0002\u001a\u00020\u00132\u0007\u0010\u0099\u0002\u001a\u00020\nJ'\u0010\u009a\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0010\u0010\u009b\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010§\u0001H\u0007J\u0013\u0010\u009c\u0002\u001a\u00020\u00132\n\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009e\u0002J\u0011\u0010\u009f\u0002\u001a\u00020\u00132\b\u0010 \u0002\u001a\u00030¡\u0002J\u001a\u0010¢\u0002\u001a\u00020\u00132\u0007\u0010&\u001a\u00030£\u00022\b\u0010\u0081\u0001\u001a\u00030¤\u0002J\u0007\u0010¥\u0002\u001a\u00020\u0013J\u000f\u0010¦\u0002\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001aJ\u000f\u0010§\u0002\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001aJ\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010©\u0002\u001a\u00030ª\u0002J\u0013\u0010¨\u0002\u001a\u00020\u00152\b\u0010«\u0002\u001a\u00030¬\u0002H\u0007J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010\u00ad\u0002\u001a\u00030®\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010¯\u0002\u001a\u00030°\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010±\u0002\u001a\u00030²\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010³\u0002\u001a\u00030´\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010µ\u0002\u001a\u00030¶\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010·\u0002\u001a\u00030¸\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010¹\u0002\u001a\u00030º\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010»\u0002\u001a\u00030¼\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010½\u0002\u001a\u00030¾\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010¿\u0002\u001a\u00030À\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010Á\u0002\u001a\u00030Â\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010Ã\u0002\u001a\u00030Ä\u0002J\u0011\u0010¨\u0002\u001a\u00020\u00152\b\u0010Å\u0002\u001a\u00030Æ\u0002J\u001c\u0010¨\u0002\u001a\u00020\u00152\u0007\u0010Ç\u0002\u001a\u00020\u001a2\b\u0010È\u0002\u001a\u00030É\u0002H\u0007J\"\u0010Ê\u0002\u001a\t\u0012\u0005\u0012\u00030®\u0001012\b\u0010Ë\u0002\u001a\u00030Ì\u00022\b\u0010^\u001a\u0004\u0018\u00010AJ\u0007\u0010Í\u0002\u001a\u00020\u0013J#\u0010Î\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.J#\u0010Ï\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020?J\u0018\u0010Ð\u0002\u001a\u00020\u00132\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Ñ\u0002"}, d2 = {"Lcom/mapbox/maps/NativeMapImpl;", "", b40.PRESENTATION_TYPE_MAP, "Lcom/mapbox/maps/Map;", "(Lcom/mapbox/maps/Map;)V", "mainHandler", "Landroid/os/Handler;", "getMap", "()Lcom/mapbox/maps/Map;", "value", "", "sizeSet", "getSizeSet$maps_sdk_release", "()Z", "setSizeSet$maps_sdk_release", "(Z)V", "sizeSetCallbackList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "", "addInteraction", "Lcom/mapbox/common/Cancelable;", "interaction", "Lcom/mapbox/maps/Interaction;", "addPersistentStyleCustomLayer", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "layerId", "layerHost", "Lcom/mapbox/maps/CustomLayerHost;", "layerPosition", "Lcom/mapbox/maps/LayerPosition;", "addPersistentStyleLayer", "properties", "Lcom/mapbox/bindgen/Value;", "addStyleCustomGeometrySource", "sourceId", "options", "Lcom/mapbox/maps/CustomGeometrySourceOptions;", "addStyleCustomLayer", "addStyleImage", "imageId", "scale", "", ContentType.Image.TYPE, "Lcom/mapbox/maps/Image;", "sdf", "stretchX", "", "Lcom/mapbox/maps/ImageStretches;", "stretchY", "content", "Lcom/mapbox/maps/ImageContent;", "addStyleLayer", "parameters", "addStyleModel", "modelId", "modelUri", "addStyleSource", "source", "addViewAnnotation", "identifier", "Lcom/mapbox/maps/ViewAnnotationOptions;", "cameraForCoordinateBounds", "Lcom/mapbox/maps/CameraOptions;", "coordinateBounds", "Lcom/mapbox/maps/CoordinateBounds;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "maxZoom", MapboxMap.QFE_OFFSET, "Lcom/mapbox/maps/ScreenCoordinate;", "(Lcom/mapbox/maps/CoordinateBounds;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/mapbox/maps/ScreenCoordinate;)Lcom/mapbox/maps/CameraOptions;", "cameraForCoordinates", "points", "", "Lcom/mapbox/geojson/Point;", "camera", "(Ljava/util/List;Lcom/mapbox/maps/CameraOptions;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Lcom/mapbox/maps/ScreenCoordinate;)Lcom/mapbox/bindgen/Expected;", "box", "Lcom/mapbox/maps/ScreenBox;", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForDrag", "fromPoint", "toPoint", "cameraForGeometry", "geometry", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/geojson/Geometry;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "coordinateBoundsForCamera", "cameraOptions", "coordinateBoundsForCameraUnwrapped", "coordinateBoundsZoomForCamera", "Lcom/mapbox/maps/CoordinateBoundsZoom;", "coordinateBoundsZoomForCameraUnwrapped", "coordinateForPixel", "screenCoordinate", "coordinateInfoForPixel", "Lcom/mapbox/maps/CoordinateInfo;", "pixel", "coordinatesForPixels", "pixels", "coordinatesInfoForPixels", "createRenderer", "destroyRenderer", "dispatch", "platformEventInfo", "Lcom/mapbox/maps/PlatformEventInfo;", "getAttributions", "getBounds", "Lcom/mapbox/maps/CameraBounds;", "getCameraState", "Lcom/mapbox/maps/CameraState;", "getCenterAltitudeMode", "Lcom/mapbox/maps/MapCenterAltitudeMode;", "getDebug", "Lcom/mapbox/maps/MapDebugOptions;", "getElevation", "point", "(Lcom/mapbox/geojson/Point;)Ljava/lang/Double;", "getFeatureState", "featureset", "Lcom/mapbox/maps/FeaturesetDescriptor;", "featureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "callback", "Lcom/mapbox/maps/QueryFeatureStateCallback;", "sourceLayerId", "getFreeCameraOptions", "Lcom/mapbox/maps/FreeCameraOptions;", "getIndoorManager", "Lcom/mapbox/maps/IndoorManager;", "getMapOptions", "Lcom/mapbox/maps/MapOptions;", "getPrefetchZoomDelta", "", "getRenderWorldCopies", "getScreenCullingShape", "Lcom/mapbox/maps/Vec2;", "getSize", "Lcom/mapbox/maps/Size;", "getStyleAtmosphereProperty", "Lcom/mapbox/maps/StylePropertyValue;", "property", "getStyleDefaultCamera", "getStyleImage", "getStyleJSON", "getStyleLayerProperties", "getStyleLayerProperty", "getStyleLayers", "Lcom/mapbox/maps/StyleObjectInfo;", "getStyleLightProperty", "id", "getStyleLights", "getStyleProjectionProperty", "getStyleSourceProperties", "getStyleSourceProperty", "getStyleSources", "getStyleTerrainProperty", "getStyleTransition", "Lcom/mapbox/maps/TransitionOptions;", "getStyleURI", "getViewAnnotationAvoidLayers", "Ljava/util/HashSet;", "getViewAnnotationOptions", "hasStyleImage", "hasStyleModel", "invalidateStyleCustomGeometrySourceRegion", "invalidateStyleCustomGeometrySourceTile", "tileId", "Lcom/mapbox/maps/CanonicalTileID;", "isGestureInProgress", "isStyleLayerPersistent", "isStyleLoaded", "isUserAnimationInProgress", "moveStyleLayer", "pixelForCoordinate", "pixelsForCoordinates", "coordinates", "queryFeatureExtensions", "sourceIdentifier", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "extension", "extensionField", "args", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lcom/mapbox/maps/QueryFeatureExtensionCallback;", "queryRenderedFeatures", "Lcom/mapbox/maps/RenderedQueryGeometry;", "Lcom/mapbox/maps/RenderedQueryOptions;", "Lcom/mapbox/maps/QueryRenderedFeaturesCallback;", "targets", "Lcom/mapbox/maps/FeaturesetQueryTarget;", "querySourceFeatures", "Lcom/mapbox/maps/SourceQueryOptions;", "Lcom/mapbox/maps/QuerySourceFeaturesCallback;", "reduceMemoryUse", "removeFeatureState", "stateKey", "Lcom/mapbox/maps/FeatureStateOperationCallback;", "removeFeatureStateExpression", "featureStateExpressionId", "", "removeStyleImage", "removeStyleLayer", "removeStyleModel", "removeStyleSource", "removeViewAnnotation", "render", "resetFeatureStateExpressions", "resetFeatureStates", "resetThreadServiceType", "setBounds", "boundOptions", "Lcom/mapbox/maps/CameraBoundsOptions;", "setCamera", "freeCameraOptions", "setCameraAnimationHint", "cameraAnimationHint", "Lcom/mapbox/maps/CameraAnimationHint;", "setCenterAltitudeMode", RtspHeaders.Values.MODE, "setConstrainMode", "constrainMode", "Lcom/mapbox/maps/ConstrainMode;", "setDebug", "list", "debugActive", "setFeatureState", "state", "setFeatureStateExpression", "expression", "setGestureInProgress", "gestureInProgress", "setNorthOrientation", "northOrientation", "Lcom/mapbox/maps/NorthOrientation;", "setPrefetchZoomDelta", "zoomDelta", "setRenderWorldCopies", "renderWorldCopies", "setScreenCullingShape", "shape", "setSize", ContentDisposition.Parameters.Size, "setStyleAtmosphere", "setStyleAtmosphereProperty", "setStyleCustomGeometrySourceTileData", "featureCollection", "setStyleGeoJSONSourceData", "dataId", "data", "Lcom/mapbox/maps/GeoJSONSourceData;", "setStyleJSON", "json", "setStyleLayerProperties", "setStyleLayerProperty", "setStyleLightProperty", "setStyleLights", "lights", "setStyleProjection", "setStyleProjectionProperty", "setStyleSourceProperties", "setStyleSourceProperty", "importId", "setStyleTerrain", "setStyleTerrainProperty", "setStyleTransition", "transitionOptions", "setStyleURI", "uri", "setTileCacheBudget", "tileCacheBudget", "Lcom/mapbox/maps/TileCacheBudget;", "setUserAnimationInProgress", "inProgress", "setViewAnnotationAvoidLayers", "layerIds", "setViewAnnotationPositionsUpdateListener", "listener", "Lcom/mapbox/maps/ViewAnnotationPositionsUpdateListener;", "setViewportMode", "viewportMode", "Lcom/mapbox/maps/ViewportMode;", "startPerformanceStatisticsCollection", "Lcom/mapbox/maps/PerformanceStatisticsOptions;", "Lcom/mapbox/maps/PerformanceStatisticsCallback;", "stopPerformanceStatisticsCollection", "styleLayerExists", "styleSourceExists", "subscribe", "cameraChangedCallback", "Lcom/mapbox/maps/CameraChangedCallback;", "cameraChangedCoalescedCallback", "Lcom/mapbox/maps/CameraChangedCoalescedCallback;", "onMapIdleListener", "Lcom/mapbox/maps/MapIdleCallback;", "mapLoadedCallback", "Lcom/mapbox/maps/MapLoadedCallback;", "mapLoadingErrorCallback", "Lcom/mapbox/maps/MapLoadingErrorCallback;", "renderFrameFinishedCallback", "Lcom/mapbox/maps/RenderFrameFinishedCallback;", "renderFrameStartedCallback", "Lcom/mapbox/maps/RenderFrameStartedCallback;", "resourceRequestCallback", "Lcom/mapbox/maps/ResourceRequestCallback;", "sourceAddedCallback", "Lcom/mapbox/maps/SourceAddedCallback;", "sourceDataLoadedCallback", "Lcom/mapbox/maps/SourceDataLoadedCallback;", "sourceRemovedCallback", "Lcom/mapbox/maps/SourceRemovedCallback;", "styleDataLoadedCallback", "Lcom/mapbox/maps/StyleDataLoadedCallback;", "styleImageMissingCallback", "Lcom/mapbox/maps/StyleImageMissingCallback;", "styleImageRemoveUnusedCallback", "Lcom/mapbox/maps/StyleImageRemoveUnusedCallback;", "styleLoadedCallback", "Lcom/mapbox/maps/StyleLoadedCallback;", "eventName", "onGenericEventsListener", "Lcom/mapbox/maps/GenericEventCallback;", "tileCover", "tileCoverOptions", "Lcom/mapbox/maps/TileCoverOptions;", "triggerRepaint", "updateStyleImageSourceImage", "updateViewAnnotation", "whenMapSizeReady", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeMapImpl {
    private final Handler mainHandler;
    private final Map map;
    private volatile boolean sizeSet;
    private CopyOnWriteArrayList<Function0<Unit>> sizeSetCallbackList;

    public NativeMapImpl(Map map) {
        map.getClass();
        this.map = map;
        this.sizeSetCallbackList = new CopyOnWriteArrayList<>();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_sizeSet_$lambda$1(NativeMapImpl nativeMapImpl) {
        nativeMapImpl.getClass();
        if (nativeMapImpl.sizeSet) {
            Iterator<T> it = nativeMapImpl.sizeSetCallbackList.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            nativeMapImpl.sizeSetCallbackList.clear();
        }
    }

    public final Cancelable addInteraction(Interaction interaction) {
        interaction.getClass();
        Cancelable cancelableAddInteraction = this.map.addInteraction(interaction);
        cancelableAddInteraction.getClass();
        return cancelableAddInteraction;
    }

    public final Expected<String, None> addPersistentStyleCustomLayer(String layerId, CustomLayerHost layerHost, LayerPosition layerPosition) {
        layerId.getClass();
        layerHost.getClass();
        Expected<String, None> expectedAddPersistentStyleCustomLayer = this.map.addPersistentStyleCustomLayer(layerId, layerHost, layerPosition);
        expectedAddPersistentStyleCustomLayer.getClass();
        return expectedAddPersistentStyleCustomLayer;
    }

    public final Expected<String, None> addPersistentStyleLayer(Value properties, LayerPosition layerPosition) {
        properties.getClass();
        Expected<String, None> expectedAddPersistentStyleLayer = this.map.addPersistentStyleLayer(properties, layerPosition);
        expectedAddPersistentStyleLayer.getClass();
        return expectedAddPersistentStyleLayer;
    }

    public final Expected<String, None> addStyleCustomGeometrySource(String sourceId, CustomGeometrySourceOptions options) {
        sourceId.getClass();
        options.getClass();
        Expected<String, None> expectedAddStyleCustomGeometrySource = this.map.addStyleCustomGeometrySource(sourceId, options);
        expectedAddStyleCustomGeometrySource.getClass();
        return expectedAddStyleCustomGeometrySource;
    }

    public final Expected<String, None> addStyleCustomLayer(String layerId, CustomLayerHost layerHost, LayerPosition layerPosition) {
        layerId.getClass();
        layerHost.getClass();
        Expected<String, None> expectedAddStyleCustomLayer = this.map.addStyleCustomLayer(layerId, layerHost, layerPosition);
        expectedAddStyleCustomLayer.getClass();
        return expectedAddStyleCustomLayer;
    }

    public final Expected<String, None> addStyleImage(String imageId, float scale, Image image, boolean sdf, List<ImageStretches> stretchX, List<ImageStretches> stretchY, ImageContent content) {
        imageId.getClass();
        image.getClass();
        stretchX.getClass();
        stretchY.getClass();
        Expected<String, None> expectedAddStyleImage = this.map.addStyleImage(imageId, scale, image, sdf, stretchX, stretchY, content);
        expectedAddStyleImage.getClass();
        return expectedAddStyleImage;
    }

    public final Expected<String, None> addStyleLayer(Value parameters, LayerPosition layerPosition) {
        parameters.getClass();
        Expected<String, None> expectedAddStyleLayer = this.map.addStyleLayer(parameters, layerPosition);
        expectedAddStyleLayer.getClass();
        return expectedAddStyleLayer;
    }

    public final Expected<String, None> addStyleModel(String modelId, String modelUri) {
        modelId.getClass();
        modelUri.getClass();
        Expected<String, None> expectedAddStyleModel = this.map.addStyleModel(modelId, modelUri);
        expectedAddStyleModel.getClass();
        return expectedAddStyleModel;
    }

    public final Expected<String, None> addStyleSource(String sourceId, Value source) {
        sourceId.getClass();
        source.getClass();
        Expected<String, None> expectedAddStyleSource = this.map.addStyleSource(sourceId, source);
        expectedAddStyleSource.getClass();
        return expectedAddStyleSource;
    }

    public final Expected<String, None> addViewAnnotation(String identifier, ViewAnnotationOptions options) {
        identifier.getClass();
        options.getClass();
        Expected<String, None> expectedAddViewAnnotation = this.map.addViewAnnotation(identifier, options);
        expectedAddViewAnnotation.getClass();
        return expectedAddViewAnnotation;
    }

    public final CameraOptions cameraForCoordinateBounds(CoordinateBounds coordinateBounds, EdgeInsets padding, Double bearing, Double pitch, Double maxZoom, ScreenCoordinate offset) {
        coordinateBounds.getClass();
        CameraOptions cameraOptionsCameraForCoordinateBounds = this.map.cameraForCoordinateBounds(coordinateBounds, padding, bearing, pitch, maxZoom, offset);
        cameraOptionsCameraForCoordinateBounds.getClass();
        return cameraOptionsCameraForCoordinateBounds;
    }

    public final CameraOptions cameraForCoordinates(List<Point> points, CameraOptions camera, ScreenBox box) {
        points.getClass();
        camera.getClass();
        box.getClass();
        CameraOptions cameraOptionsCameraForCoordinates = this.map.cameraForCoordinates(points, camera, box);
        cameraOptionsCameraForCoordinates.getClass();
        return cameraOptionsCameraForCoordinates;
    }

    public final CameraOptions cameraForDrag(ScreenCoordinate fromPoint, ScreenCoordinate toPoint) {
        fromPoint.getClass();
        toPoint.getClass();
        CameraOptions cameraOptionsCameraForDrag = this.map.cameraForDrag(fromPoint, toPoint);
        cameraOptionsCameraForDrag.getClass();
        return cameraOptionsCameraForDrag;
    }

    public final CameraOptions cameraForGeometry(Geometry geometry, EdgeInsets padding, Double bearing, Double pitch) {
        geometry.getClass();
        CameraOptions cameraOptionsCameraForGeometry = this.map.cameraForGeometry(geometry, padding, bearing, pitch);
        cameraOptionsCameraForGeometry.getClass();
        return cameraOptionsCameraForGeometry;
    }

    public final CoordinateBounds coordinateBoundsForCamera(CameraOptions cameraOptions) {
        cameraOptions.getClass();
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = this.map.coordinateBoundsForCamera(cameraOptions);
        coordinateBoundsCoordinateBoundsForCamera.getClass();
        return coordinateBoundsCoordinateBoundsForCamera;
    }

    public final CoordinateBounds coordinateBoundsForCameraUnwrapped(CameraOptions cameraOptions) {
        cameraOptions.getClass();
        CoordinateBounds coordinateBoundsCoordinateBoundsForCameraUnwrapped = this.map.coordinateBoundsForCameraUnwrapped(cameraOptions);
        coordinateBoundsCoordinateBoundsForCameraUnwrapped.getClass();
        return coordinateBoundsCoordinateBoundsForCameraUnwrapped;
    }

    public final CoordinateBoundsZoom coordinateBoundsZoomForCamera(CameraOptions camera) {
        camera.getClass();
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCamera = this.map.coordinateBoundsZoomForCamera(camera);
        coordinateBoundsZoomCoordinateBoundsZoomForCamera.getClass();
        return coordinateBoundsZoomCoordinateBoundsZoomForCamera;
    }

    public final CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(CameraOptions cameraOptions) {
        cameraOptions.getClass();
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped = this.map.coordinateBoundsZoomForCameraUnwrapped(cameraOptions);
        coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped.getClass();
        return coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped;
    }

    public final Point coordinateForPixel(ScreenCoordinate screenCoordinate) {
        screenCoordinate.getClass();
        Point pointCoordinateForPixel = this.map.coordinateForPixel(screenCoordinate);
        pointCoordinateForPixel.getClass();
        return pointCoordinateForPixel;
    }

    public final CoordinateInfo coordinateInfoForPixel(ScreenCoordinate pixel) {
        pixel.getClass();
        CoordinateInfo coordinateInfoCoordinateInfoForPixel = this.map.coordinateInfoForPixel(pixel);
        coordinateInfoCoordinateInfoForPixel.getClass();
        return coordinateInfoCoordinateInfoForPixel;
    }

    public final List<Point> coordinatesForPixels(List<ScreenCoordinate> pixels) {
        pixels.getClass();
        List<Point> listCoordinatesForPixels = this.map.coordinatesForPixels(pixels);
        listCoordinatesForPixels.getClass();
        return listCoordinatesForPixels;
    }

    public final List<CoordinateInfo> coordinatesInfoForPixels(List<ScreenCoordinate> pixels) {
        pixels.getClass();
        List<CoordinateInfo> listCoordinatesInfoForPixels = this.map.coordinatesInfoForPixels(pixels);
        listCoordinatesInfoForPixels.getClass();
        return listCoordinatesInfoForPixels;
    }

    public final void createRenderer() {
        this.map.createRenderer();
    }

    public final void destroyRenderer() {
        this.map.destroyRenderer();
    }

    public final void dispatch(PlatformEventInfo platformEventInfo) {
        platformEventInfo.getClass();
        this.map.dispatch(platformEventInfo);
    }

    public final List<String> getAttributions() {
        List<String> attributions = this.map.getAttributions();
        attributions.getClass();
        return attributions;
    }

    public final CameraBounds getBounds() {
        CameraBounds bounds = this.map.getBounds();
        bounds.getClass();
        return bounds;
    }

    public final CameraState getCameraState() {
        CameraState cameraState = this.map.getCameraState();
        cameraState.getClass();
        return cameraState;
    }

    public final MapCenterAltitudeMode getCenterAltitudeMode() {
        MapCenterAltitudeMode centerAltitudeMode = this.map.getCenterAltitudeMode();
        centerAltitudeMode.getClass();
        return centerAltitudeMode;
    }

    public final List<MapDebugOptions> getDebug() {
        List<MapDebugOptions> debug = this.map.getDebug();
        debug.getClass();
        return debug;
    }

    public final Double getElevation(Point point) {
        point.getClass();
        return this.map.getElevation(point);
    }

    public final Cancelable getFeatureState(String sourceId, String sourceLayerId, String featureId, QueryFeatureStateCallback callback) {
        sourceId.getClass();
        featureId.getClass();
        callback.getClass();
        Cancelable featureState = this.map.getFeatureState(sourceId, sourceLayerId, featureId, callback);
        featureState.getClass();
        return featureState;
    }

    public final FreeCameraOptions getFreeCameraOptions() {
        FreeCameraOptions freeCameraOptions = this.map.getFreeCameraOptions();
        freeCameraOptions.getClass();
        return freeCameraOptions;
    }

    public final IndoorManager getIndoorManager() {
        IndoorManager indoorManager = this.map.getIndoorManager();
        indoorManager.getClass();
        return indoorManager;
    }

    public final Map getMap() {
        return this.map;
    }

    public final MapOptions getMapOptions() {
        MapOptions mapOptions = this.map.getMapOptions();
        mapOptions.getClass();
        return mapOptions;
    }

    public final byte getPrefetchZoomDelta() {
        return this.map.getPrefetchZoomDelta();
    }

    public final boolean getRenderWorldCopies() {
        return this.map.getRenderWorldCopies();
    }

    public final List<Vec2> getScreenCullingShape() {
        List<Vec2> screenCullingShape = this.map.getScreenCullingShape();
        screenCullingShape.getClass();
        return screenCullingShape;
    }

    public final Size getSize() {
        Size size = this.map.getSize();
        size.getClass();
        return size;
    }

    /* JADX INFO: renamed from: getSizeSet$maps_sdk_release, reason: from getter */
    public final boolean getSizeSet() {
        return this.sizeSet;
    }

    public final StylePropertyValue getStyleAtmosphereProperty(String property) {
        property.getClass();
        StylePropertyValue styleAtmosphereProperty = this.map.getStyleAtmosphereProperty(property);
        styleAtmosphereProperty.getClass();
        return styleAtmosphereProperty;
    }

    public final CameraOptions getStyleDefaultCamera() {
        CameraOptions styleDefaultCamera = this.map.getStyleDefaultCamera();
        styleDefaultCamera.getClass();
        return styleDefaultCamera;
    }

    public final Image getStyleImage(String imageId) {
        imageId.getClass();
        return this.map.getStyleImage(imageId);
    }

    public final String getStyleJSON() {
        String styleJSON = this.map.getStyleJSON();
        styleJSON.getClass();
        return styleJSON;
    }

    public final Expected<String, Value> getStyleLayerProperties(String layerId) {
        layerId.getClass();
        Expected<String, Value> styleLayerProperties = this.map.getStyleLayerProperties(layerId);
        styleLayerProperties.getClass();
        return styleLayerProperties;
    }

    public final StylePropertyValue getStyleLayerProperty(String layerId, String property) {
        layerId.getClass();
        property.getClass();
        StylePropertyValue styleLayerProperty = this.map.getStyleLayerProperty(layerId, property);
        styleLayerProperty.getClass();
        return styleLayerProperty;
    }

    public final List<StyleObjectInfo> getStyleLayers() {
        List<StyleObjectInfo> styleLayers = this.map.getStyleLayers();
        styleLayers.getClass();
        return styleLayers;
    }

    public final StylePropertyValue getStyleLightProperty(String id, String property) {
        id.getClass();
        property.getClass();
        StylePropertyValue styleLightProperty = this.map.getStyleLightProperty(id, property);
        styleLightProperty.getClass();
        return styleLightProperty;
    }

    public final List<StyleObjectInfo> getStyleLights() {
        List<StyleObjectInfo> styleLights = this.map.getStyleLights();
        styleLights.getClass();
        return styleLights;
    }

    public final StylePropertyValue getStyleProjectionProperty(String property) {
        property.getClass();
        StylePropertyValue styleProjectionProperty = this.map.getStyleProjectionProperty(property);
        styleProjectionProperty.getClass();
        return styleProjectionProperty;
    }

    public final Expected<String, Value> getStyleSourceProperties(String sourceId) {
        sourceId.getClass();
        Expected<String, Value> styleSourceProperties = this.map.getStyleSourceProperties(sourceId);
        styleSourceProperties.getClass();
        return styleSourceProperties;
    }

    public final StylePropertyValue getStyleSourceProperty(String sourceId, String property) {
        sourceId.getClass();
        property.getClass();
        StylePropertyValue styleSourceProperty = this.map.getStyleSourceProperty(sourceId, property);
        styleSourceProperty.getClass();
        return styleSourceProperty;
    }

    public final List<StyleObjectInfo> getStyleSources() {
        List<StyleObjectInfo> styleSources = this.map.getStyleSources();
        styleSources.getClass();
        return styleSources;
    }

    public final StylePropertyValue getStyleTerrainProperty(String property) {
        property.getClass();
        StylePropertyValue styleTerrainProperty = this.map.getStyleTerrainProperty(property);
        styleTerrainProperty.getClass();
        return styleTerrainProperty;
    }

    public final TransitionOptions getStyleTransition() {
        TransitionOptions styleTransition = this.map.getStyleTransition();
        styleTransition.getClass();
        return styleTransition;
    }

    public final String getStyleURI() {
        String styleURI = this.map.getStyleURI();
        styleURI.getClass();
        return styleURI;
    }

    public final HashSet<String> getViewAnnotationAvoidLayers() {
        HashSet<String> viewAnnotationAvoidLayers = this.map.getViewAnnotationAvoidLayers();
        viewAnnotationAvoidLayers.getClass();
        return viewAnnotationAvoidLayers;
    }

    public final Expected<String, ViewAnnotationOptions> getViewAnnotationOptions(String identifier) {
        identifier.getClass();
        Expected<String, ViewAnnotationOptions> viewAnnotationOptions = this.map.getViewAnnotationOptions(identifier);
        viewAnnotationOptions.getClass();
        return viewAnnotationOptions;
    }

    public final boolean hasStyleImage(String imageId) {
        imageId.getClass();
        return this.map.hasStyleImage(imageId);
    }

    public final boolean hasStyleModel(String modelId) {
        modelId.getClass();
        return this.map.hasStyleModel(modelId);
    }

    public final Expected<String, None> invalidateStyleCustomGeometrySourceRegion(String sourceId, CoordinateBounds coordinateBounds) {
        sourceId.getClass();
        coordinateBounds.getClass();
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceRegion = this.map.invalidateStyleCustomGeometrySourceRegion(sourceId, coordinateBounds);
        expectedInvalidateStyleCustomGeometrySourceRegion.getClass();
        return expectedInvalidateStyleCustomGeometrySourceRegion;
    }

    public final Expected<String, None> invalidateStyleCustomGeometrySourceTile(String sourceId, CanonicalTileID tileId) {
        sourceId.getClass();
        tileId.getClass();
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceTile = this.map.invalidateStyleCustomGeometrySourceTile(sourceId, tileId);
        expectedInvalidateStyleCustomGeometrySourceTile.getClass();
        return expectedInvalidateStyleCustomGeometrySourceTile;
    }

    public final boolean isGestureInProgress() {
        return this.map.isGestureInProgress();
    }

    public final Expected<String, Boolean> isStyleLayerPersistent(String layerId) {
        layerId.getClass();
        Expected<String, Boolean> expectedIsStyleLayerPersistent = this.map.isStyleLayerPersistent(layerId);
        expectedIsStyleLayerPersistent.getClass();
        return expectedIsStyleLayerPersistent;
    }

    public final boolean isStyleLoaded() {
        return this.map.isStyleLoaded();
    }

    public final boolean isUserAnimationInProgress() {
        return this.map.isUserAnimationInProgress();
    }

    public final Expected<String, None> moveStyleLayer(String layerId, LayerPosition layerPosition) {
        layerId.getClass();
        Expected<String, None> expectedMoveStyleLayer = this.map.moveStyleLayer(layerId, layerPosition);
        expectedMoveStyleLayer.getClass();
        return expectedMoveStyleLayer;
    }

    public final ScreenCoordinate pixelForCoordinate(Point pixel) {
        pixel.getClass();
        ScreenCoordinate screenCoordinatePixelForCoordinate = this.map.pixelForCoordinate(pixel);
        screenCoordinatePixelForCoordinate.getClass();
        return screenCoordinatePixelForCoordinate;
    }

    public final List<ScreenCoordinate> pixelsForCoordinates(List<Point> coordinates) {
        coordinates.getClass();
        List<ScreenCoordinate> listPixelsForCoordinates = this.map.pixelsForCoordinates(coordinates);
        listPixelsForCoordinates.getClass();
        return listPixelsForCoordinates;
    }

    public final Cancelable queryFeatureExtensions(String sourceIdentifier, Feature feature, String extension, String extensionField, HashMap<String, Value> args, QueryFeatureExtensionCallback callback) {
        sourceIdentifier.getClass();
        feature.getClass();
        extension.getClass();
        extensionField.getClass();
        callback.getClass();
        Cancelable cancelableQueryFeatureExtensions = this.map.queryFeatureExtensions(sourceIdentifier, feature, extension, extensionField, args, callback);
        cancelableQueryFeatureExtensions.getClass();
        return cancelableQueryFeatureExtensions;
    }

    public final Cancelable queryRenderedFeatures(RenderedQueryGeometry geometry, RenderedQueryOptions options, QueryRenderedFeaturesCallback callback) {
        geometry.getClass();
        options.getClass();
        callback.getClass();
        Cancelable cancelableQueryRenderedFeatures = this.map.queryRenderedFeatures(geometry, options, callback);
        cancelableQueryRenderedFeatures.getClass();
        return cancelableQueryRenderedFeatures;
    }

    public final Cancelable querySourceFeatures(String sourceId, SourceQueryOptions options, QuerySourceFeaturesCallback callback) {
        sourceId.getClass();
        options.getClass();
        callback.getClass();
        Cancelable cancelableQuerySourceFeatures = this.map.querySourceFeatures(sourceId, options, callback);
        cancelableQuerySourceFeatures.getClass();
        return cancelableQuerySourceFeatures;
    }

    public final void reduceMemoryUse() {
        this.map.reduceMemoryUse();
    }

    public final Cancelable removeFeatureState(String sourceId, String sourceLayerId, String featureId, String stateKey, FeatureStateOperationCallback callback) {
        sourceId.getClass();
        featureId.getClass();
        callback.getClass();
        Cancelable cancelableRemoveFeatureState = this.map.removeFeatureState(sourceId, sourceLayerId, featureId, stateKey, callback);
        cancelableRemoveFeatureState.getClass();
        return cancelableRemoveFeatureState;
    }

    public final void removeFeatureStateExpression(int featureStateExpressionId, FeatureStateOperationCallback callback) {
        callback.getClass();
        this.map.removeFeatureStateExpression(featureStateExpressionId, callback);
    }

    public final Expected<String, None> removeStyleImage(String imageId) {
        imageId.getClass();
        Expected<String, None> expectedRemoveStyleImage = this.map.removeStyleImage(imageId);
        expectedRemoveStyleImage.getClass();
        return expectedRemoveStyleImage;
    }

    public final Expected<String, None> removeStyleLayer(String layerId) {
        layerId.getClass();
        Expected<String, None> expectedRemoveStyleLayer = this.map.removeStyleLayer(layerId);
        expectedRemoveStyleLayer.getClass();
        return expectedRemoveStyleLayer;
    }

    public final Expected<String, None> removeStyleModel(String modelId) {
        modelId.getClass();
        Expected<String, None> expectedRemoveStyleModel = this.map.removeStyleModel(modelId);
        expectedRemoveStyleModel.getClass();
        return expectedRemoveStyleModel;
    }

    public final Expected<String, None> removeStyleSource(String sourceId) {
        sourceId.getClass();
        Expected<String, None> expectedRemoveStyleSource = this.map.removeStyleSource(sourceId);
        expectedRemoveStyleSource.getClass();
        return expectedRemoveStyleSource;
    }

    public final Expected<String, None> removeViewAnnotation(String identifier) {
        identifier.getClass();
        Expected<String, None> expectedRemoveViewAnnotation = this.map.removeViewAnnotation(identifier);
        expectedRemoveViewAnnotation.getClass();
        return expectedRemoveViewAnnotation;
    }

    public final void render() {
        this.map.render();
    }

    public final void resetFeatureStateExpressions(FeatureStateOperationCallback callback) {
        callback.getClass();
        this.map.resetFeatureStateExpressions(callback);
    }

    public final Cancelable resetFeatureStates(String sourceId, String sourceLayerId, FeatureStateOperationCallback callback) {
        sourceId.getClass();
        callback.getClass();
        Cancelable cancelableResetFeatureStates = this.map.resetFeatureStates(sourceId, sourceLayerId, callback);
        cancelableResetFeatureStates.getClass();
        return cancelableResetFeatureStates;
    }

    public final void resetThreadServiceType() {
        this.map.resetThreadServiceType();
    }

    public final Expected<String, None> setBounds(CameraBoundsOptions boundOptions) {
        boundOptions.getClass();
        Expected<String, None> bounds = this.map.setBounds(boundOptions);
        bounds.getClass();
        return bounds;
    }

    public final void setCamera(CameraOptions cameraOptions) {
        cameraOptions.getClass();
        this.map.setCamera(cameraOptions);
    }

    public final void setCameraAnimationHint(CameraAnimationHint cameraAnimationHint) {
        cameraAnimationHint.getClass();
        this.map.setCameraAnimationHint(cameraAnimationHint);
    }

    public final void setCenterAltitudeMode(MapCenterAltitudeMode mode) {
        mode.getClass();
        this.map.setCenterAltitudeMode(mode);
    }

    public final void setConstrainMode(ConstrainMode constrainMode) {
        constrainMode.getClass();
        this.map.setConstrainMode(constrainMode);
    }

    public final void setDebug(List<? extends MapDebugOptions> list, boolean debugActive) {
        list.getClass();
        this.map.setDebug(list, debugActive);
    }

    public final Cancelable setFeatureState(String sourceId, String sourceLayerId, String featureId, Value state, FeatureStateOperationCallback callback) {
        sourceId.getClass();
        featureId.getClass();
        state.getClass();
        callback.getClass();
        Cancelable featureState = this.map.setFeatureState(sourceId, sourceLayerId, featureId, state, callback);
        featureState.getClass();
        return featureState;
    }

    public final void setFeatureStateExpression(int featureStateExpressionId, FeaturesetDescriptor featureset, Value expression, Value state, FeatureStateOperationCallback callback) {
        featureset.getClass();
        expression.getClass();
        state.getClass();
        callback.getClass();
        this.map.setFeatureStateExpression(featureStateExpressionId, featureset, expression, state, callback);
    }

    public final void setGestureInProgress(boolean gestureInProgress) {
        this.map.setGestureInProgress(gestureInProgress);
    }

    public final void setNorthOrientation(NorthOrientation northOrientation) {
        northOrientation.getClass();
        this.map.setNorthOrientation(northOrientation);
    }

    public final void setPrefetchZoomDelta(byte zoomDelta) {
        this.map.setPrefetchZoomDelta(zoomDelta);
    }

    public final void setRenderWorldCopies(boolean renderWorldCopies) {
        this.map.setRenderWorldCopies(renderWorldCopies);
    }

    public final void setScreenCullingShape(List<Vec2> shape) {
        shape.getClass();
        this.map.setScreenCullingShape(shape);
    }

    public final void setSize(Size size) {
        size.getClass();
        this.map.setSize(size);
        setSizeSet$maps_sdk_release(true);
    }

    public final synchronized void setSizeSet$maps_sdk_release(boolean z) {
        if (z) {
            try {
                if (!this.sizeSet) {
                    if (Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
                        Iterator<T> it = this.sizeSetCallbackList.iterator();
                        while (it.hasNext()) {
                            ((Function0) it.next()).invoke();
                        }
                        this.sizeSetCallbackList.clear();
                    } else {
                        this.mainHandler.post(new vke(this, (byte) 12));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.sizeSet = z;
    }

    public final Expected<String, None> setStyleAtmosphere(Value properties) {
        properties.getClass();
        Expected<String, None> styleAtmosphere = this.map.setStyleAtmosphere(properties);
        styleAtmosphere.getClass();
        return styleAtmosphere;
    }

    public final Expected<String, None> setStyleAtmosphereProperty(String property, Value value) {
        property.getClass();
        value.getClass();
        Expected<String, None> styleAtmosphereProperty = this.map.setStyleAtmosphereProperty(property, value);
        styleAtmosphereProperty.getClass();
        return styleAtmosphereProperty;
    }

    public final Expected<String, None> setStyleCustomGeometrySourceTileData(String sourceId, CanonicalTileID tileId, List<Feature> featureCollection) {
        sourceId.getClass();
        tileId.getClass();
        featureCollection.getClass();
        Expected<String, None> styleCustomGeometrySourceTileData = this.map.setStyleCustomGeometrySourceTileData(sourceId, tileId, featureCollection);
        styleCustomGeometrySourceTileData.getClass();
        return styleCustomGeometrySourceTileData;
    }

    public final Expected<String, None> setStyleGeoJSONSourceData(String sourceId, String dataId, GeoJSONSourceData data) {
        sourceId.getClass();
        dataId.getClass();
        data.getClass();
        Expected<String, None> styleGeoJSONSourceData = this.map.setStyleGeoJSONSourceData(sourceId, dataId, data);
        styleGeoJSONSourceData.getClass();
        return styleGeoJSONSourceData;
    }

    public final void setStyleJSON(String json) {
        json.getClass();
        this.map.setStyleJSON(json);
    }

    public final Expected<String, None> setStyleLayerProperties(String layerId, Value properties) {
        layerId.getClass();
        properties.getClass();
        Expected<String, None> styleLayerProperties = this.map.setStyleLayerProperties(layerId, properties);
        styleLayerProperties.getClass();
        return styleLayerProperties;
    }

    public final Expected<String, None> setStyleLayerProperty(String layerId, String property, Value value) {
        layerId.getClass();
        property.getClass();
        value.getClass();
        Expected<String, None> styleLayerProperty = this.map.setStyleLayerProperty(layerId, property, value);
        styleLayerProperty.getClass();
        return styleLayerProperty;
    }

    public final Expected<String, None> setStyleLightProperty(String id, String property, Value value) {
        id.getClass();
        property.getClass();
        value.getClass();
        Expected<String, None> styleLightProperty = this.map.setStyleLightProperty(id, property, value);
        styleLightProperty.getClass();
        return styleLightProperty;
    }

    public final Expected<String, None> setStyleLights(Value lights) {
        lights.getClass();
        Expected<String, None> styleLights = this.map.setStyleLights(lights);
        styleLights.getClass();
        return styleLights;
    }

    public final Expected<String, None> setStyleProjection(Value properties) {
        properties.getClass();
        Expected<String, None> styleProjection = this.map.setStyleProjection(properties);
        styleProjection.getClass();
        return styleProjection;
    }

    public final Expected<String, None> setStyleProjectionProperty(String property, Value value) {
        property.getClass();
        value.getClass();
        Expected<String, None> styleProjectionProperty = this.map.setStyleProjectionProperty(property, value);
        styleProjectionProperty.getClass();
        return styleProjectionProperty;
    }

    public final Expected<String, None> setStyleSourceProperties(String sourceId, Value properties) {
        sourceId.getClass();
        properties.getClass();
        Expected<String, None> styleSourceProperties = this.map.setStyleSourceProperties(sourceId, properties);
        styleSourceProperties.getClass();
        return styleSourceProperties;
    }

    public final Expected<String, None> setStyleSourceProperty(String importId, String sourceId, String property, Value value) {
        importId.getClass();
        sourceId.getClass();
        property.getClass();
        value.getClass();
        Expected<String, None> styleSourceProperty = this.map.setStyleSourceProperty(importId, sourceId, property, value);
        styleSourceProperty.getClass();
        return styleSourceProperty;
    }

    public final Expected<String, None> setStyleTerrain(Value properties) {
        properties.getClass();
        Expected<String, None> styleTerrain = this.map.setStyleTerrain(properties);
        styleTerrain.getClass();
        return styleTerrain;
    }

    public final Expected<String, None> setStyleTerrainProperty(String property, Value value) {
        property.getClass();
        value.getClass();
        Expected<String, None> styleTerrainProperty = this.map.setStyleTerrainProperty(property, value);
        styleTerrainProperty.getClass();
        return styleTerrainProperty;
    }

    public final void setStyleTransition(TransitionOptions transitionOptions) {
        transitionOptions.getClass();
        this.map.setStyleTransition(transitionOptions);
    }

    public final void setStyleURI(String uri) {
        uri.getClass();
        this.map.setStyleURI(uri);
    }

    public final void setTileCacheBudget(TileCacheBudget tileCacheBudget) {
        this.map.setTileCacheBudget(tileCacheBudget);
    }

    public final void setUserAnimationInProgress(boolean inProgress) {
        this.map.setUserAnimationInProgress(inProgress);
    }

    public final Expected<String, None> setViewAnnotationAvoidLayers(HashSet<String> layerIds) {
        Expected<String, None> viewAnnotationAvoidLayers = this.map.setViewAnnotationAvoidLayers(layerIds);
        viewAnnotationAvoidLayers.getClass();
        return viewAnnotationAvoidLayers;
    }

    public final void setViewAnnotationPositionsUpdateListener(ViewAnnotationPositionsUpdateListener listener) {
        this.map.setViewAnnotationPositionsUpdateListener(listener);
    }

    public final void setViewportMode(ViewportMode viewportMode) {
        viewportMode.getClass();
        this.map.setViewportMode(viewportMode);
    }

    public final void startPerformanceStatisticsCollection(PerformanceStatisticsOptions options, PerformanceStatisticsCallback callback) {
        options.getClass();
        callback.getClass();
        this.map.startPerformanceStatisticsCollection(options, callback);
    }

    public final void stopPerformanceStatisticsCollection() {
        this.map.stopPerformanceStatisticsCollection();
    }

    public final boolean styleLayerExists(String layerId) {
        layerId.getClass();
        return this.map.styleLayerExists(layerId);
    }

    public final boolean styleSourceExists(String sourceId) {
        sourceId.getClass();
        return this.map.styleSourceExists(sourceId);
    }

    public final Cancelable subscribe(String eventName, GenericEventCallback onGenericEventsListener) {
        eventName.getClass();
        onGenericEventsListener.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(eventName, onGenericEventsListener);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final List<CanonicalTileID> tileCover(TileCoverOptions tileCoverOptions, CameraOptions cameraOptions) {
        tileCoverOptions.getClass();
        List<CanonicalTileID> listTileCover = this.map.tileCover(tileCoverOptions, cameraOptions);
        listTileCover.getClass();
        return listTileCover;
    }

    public final void triggerRepaint() {
        this.map.triggerRepaint();
    }

    public final Expected<String, None> updateStyleImageSourceImage(String sourceId, Image image) {
        sourceId.getClass();
        image.getClass();
        Expected<String, None> expectedUpdateStyleImageSourceImage = this.map.updateStyleImageSourceImage(sourceId, image);
        expectedUpdateStyleImageSourceImage.getClass();
        return expectedUpdateStyleImageSourceImage;
    }

    public final Expected<String, None> updateViewAnnotation(String identifier, ViewAnnotationOptions options) {
        identifier.getClass();
        options.getClass();
        Expected<String, None> expectedUpdateViewAnnotation = this.map.updateViewAnnotation(identifier, options);
        expectedUpdateViewAnnotation.getClass();
        return expectedUpdateViewAnnotation;
    }

    public final void whenMapSizeReady(Function0<Unit> callback) {
        callback.getClass();
        if (this.sizeSet) {
            callback.invoke();
        } else {
            this.sizeSetCallbackList.add(callback);
        }
    }

    public final void setCamera(FreeCameraOptions freeCameraOptions) {
        freeCameraOptions.getClass();
        this.map.setCamera(freeCameraOptions);
    }

    public final Cancelable resetFeatureStates(FeaturesetDescriptor featureset, FeatureStateOperationCallback callback) {
        featureset.getClass();
        callback.getClass();
        Cancelable cancelableResetFeatureStates = this.map.resetFeatureStates(featureset, callback);
        cancelableResetFeatureStates.getClass();
        return cancelableResetFeatureStates;
    }

    public final Cancelable subscribe(MapIdleCallback onMapIdleListener) {
        onMapIdleListener.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(onMapIdleListener);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(MapLoadingErrorCallback mapLoadingErrorCallback) {
        mapLoadingErrorCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(mapLoadingErrorCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(StyleLoadedCallback styleLoadedCallback) {
        styleLoadedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(styleLoadedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final CameraOptions cameraForCoordinates(List<Point> points, EdgeInsets padding, Double bearing, Double pitch) {
        points.getClass();
        CameraOptions cameraOptionsCameraForCoordinates = this.map.cameraForCoordinates(points, padding, bearing, pitch);
        cameraOptionsCameraForCoordinates.getClass();
        return cameraOptionsCameraForCoordinates;
    }

    public final Cancelable getFeatureState(FeaturesetDescriptor featureset, FeaturesetFeatureId featureId, QueryFeatureStateCallback callback) {
        featureset.getClass();
        featureId.getClass();
        callback.getClass();
        Cancelable featureState = this.map.getFeatureState(featureset, featureId, callback);
        featureState.getClass();
        return featureState;
    }

    public final Cancelable queryRenderedFeatures(RenderedQueryGeometry geometry, List<FeaturesetQueryTarget> targets, QueryRenderedFeaturesCallback callback) {
        geometry.getClass();
        targets.getClass();
        callback.getClass();
        Cancelable cancelableQueryRenderedFeatures = this.map.queryRenderedFeatures(geometry, targets, callback);
        cancelableQueryRenderedFeatures.getClass();
        return cancelableQueryRenderedFeatures;
    }

    public final Cancelable removeFeatureState(FeaturesetDescriptor featureset, FeaturesetFeatureId featureId, String stateKey, FeatureStateOperationCallback callback) {
        featureset.getClass();
        featureId.getClass();
        callback.getClass();
        Cancelable cancelableRemoveFeatureState = this.map.removeFeatureState(featureset, featureId, stateKey, callback);
        cancelableRemoveFeatureState.getClass();
        return cancelableRemoveFeatureState;
    }

    public final Cancelable subscribe(StyleDataLoadedCallback styleDataLoadedCallback) {
        styleDataLoadedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(styleDataLoadedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Expected<String, CameraOptions> cameraForCoordinates(List<Point> points, CameraOptions camera, EdgeInsets padding, Double maxZoom, ScreenCoordinate offset) {
        points.getClass();
        camera.getClass();
        Expected<String, CameraOptions> expectedCameraForCoordinates = this.map.cameraForCoordinates(points, camera, padding, maxZoom, offset);
        expectedCameraForCoordinates.getClass();
        return expectedCameraForCoordinates;
    }

    public final Cancelable subscribe(SourceDataLoadedCallback sourceDataLoadedCallback) {
        sourceDataLoadedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(sourceDataLoadedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(SourceAddedCallback sourceAddedCallback) {
        sourceAddedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(sourceAddedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable setFeatureState(FeaturesetDescriptor featureset, FeaturesetFeatureId featureId, Value state, FeatureStateOperationCallback callback) {
        featureset.getClass();
        featureId.getClass();
        state.getClass();
        callback.getClass();
        Cancelable featureState = this.map.setFeatureState(featureset, featureId, state, callback);
        featureState.getClass();
        return featureState;
    }

    public final Expected<String, None> setStyleSourceProperty(String sourceId, String property, Value value) {
        sourceId.getClass();
        property.getClass();
        value.getClass();
        Expected<String, None> styleSourceProperty = this.map.setStyleSourceProperty(sourceId, property, value);
        styleSourceProperty.getClass();
        return styleSourceProperty;
    }

    public final Cancelable subscribe(SourceRemovedCallback sourceRemovedCallback) {
        sourceRemovedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(sourceRemovedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(StyleImageMissingCallback styleImageMissingCallback) {
        styleImageMissingCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(styleImageMissingCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(StyleImageRemoveUnusedCallback styleImageRemoveUnusedCallback) {
        styleImageRemoveUnusedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(styleImageRemoveUnusedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(CameraChangedCallback cameraChangedCallback) {
        cameraChangedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(cameraChangedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(CameraChangedCoalescedCallback cameraChangedCoalescedCallback) {
        cameraChangedCoalescedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(cameraChangedCoalescedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(RenderFrameStartedCallback renderFrameStartedCallback) {
        renderFrameStartedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(renderFrameStartedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(RenderFrameFinishedCallback renderFrameFinishedCallback) {
        renderFrameFinishedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(renderFrameFinishedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(ResourceRequestCallback resourceRequestCallback) {
        resourceRequestCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(resourceRequestCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }

    public final Cancelable subscribe(MapLoadedCallback mapLoadedCallback) {
        mapLoadedCallback.getClass();
        Cancelable cancelableSubscribe = this.map.subscribe(mapLoadedCallback);
        cancelableSubscribe.getClass();
        return cancelableSubscribe;
    }
}
