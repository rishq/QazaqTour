package defpackage;

import android.os.Parcelable;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.permission.Permission;
import androidx.health.platform.client.proto.k;
import androidx.health.platform.client.proto.p;
import androidx.health.platform.client.proto.q;
import androidx.health.platform.client.proto.r;
import androidx.health.platform.client.proto.s;
import androidx.health.platform.client.request.RequestContext;
import androidx.health.platform.client.request.UpsertDataRequest;
import androidx.health.platform.client.response.InsertDataResponse;
import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.internal.locators.ComposeViewTargetLocator;
import com.amplitude.core.platform.Plugin;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.compose.style.sources.SourceState$Holder;
import com.mapbox.maps.extension.compose.style.terrain.generated.TerrainState$Holder;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vxr extends unh implements Function1 {
    public static final vxr i;
    public static final vxr j;
    public static final vxr k;
    public static final vxr l;
    public static final vxr m;
    public static final vxr n;
    public static final vxr o;
    public static final vxr p;
    public static final vxr q;
    public static final vxr r;
    public static final vxr s;
    public static final vxr t;
    public static final vxr u;
    public static final vxr v;
    public static final vxr w;
    public final /* synthetic */ byte h;

    static {
        int i2 = 1;
        i = new vxr(i2, (byte) 0);
        j = new vxr(i2, (byte) 1);
        k = new vxr(i2, (byte) 2);
        l = new vxr(i2, (byte) 3);
        m = new vxr(i2, (byte) 4);
        n = new vxr(i2, (byte) 5);
        o = new vxr(i2, (byte) 6);
        p = new vxr(i2, (byte) 7);
        q = new vxr(i2, (byte) 8);
        r = new vxr(i2, (byte) 9);
        s = new vxr(i2, (byte) 10);
        t = new vxr(i2, (byte) 11);
        u = new vxr(i2, (byte) 12);
        v = new vxr(i2, HttpConstants.CR);
        w = new vxr(i2, (byte) 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vxr(long j2) {
        super(1);
        this.h = (byte) 15;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        lxr lxrVar;
        switch (this.h) {
            case 0:
                SourceState$Holder sourceState$Holder = (SourceState$Holder) obj;
                sourceState$Holder.getClass();
                String str = sourceState$Holder.b;
                LinkedHashMap linkedHashMap = sourceState$Holder.c;
                Pair pair = (Pair) linkedHashMap.get(RtspHeaders.Values.URL);
                jdx jdxVar = pair != null ? new jdx((Value) pair.c) : jdx.b;
                Pair pair2 = (Pair) linkedHashMap.get("tiles");
                cdx cdxVar = pair2 != null ? new cdx((Value) pair2.c) : cdx.b;
                Pair pair3 = (Pair) linkedHashMap.get("bounds");
                ml9 ml9Var = pair3 != null ? new ml9((Value) pair3.c) : ml9.b;
                Pair pair4 = (Pair) linkedHashMap.get("minzoom");
                ujj ujjVar = pair4 != null ? new ujj((Value) pair4.c) : ujj.b;
                Pair pair5 = (Pair) linkedHashMap.get("maxzoom");
                ujj ujjVar2 = pair5 != null ? new ujj((Value) pair5.c) : ujj.b;
                Pair pair6 = (Pair) linkedHashMap.get("tileSize");
                ujj ujjVar3 = pair6 != null ? new ujj((Value) pair6.c) : ujj.b;
                Pair pair7 = (Pair) linkedHashMap.get("scheme");
                bxu bxuVar = pair7 != null ? new bxu((Value) pair7.c) : bxu.b;
                Pair pair8 = (Pair) linkedHashMap.get("attribution");
                jdx jdxVar2 = pair8 != null ? new jdx((Value) pair8.c) : jdx.b;
                Pair pair9 = (Pair) linkedHashMap.get("volatile");
                lg3 lg3Var = pair9 != null ? new lg3((Value) pair9.c) : lg3.b;
                Pair pair10 = (Pair) linkedHashMap.get("prefetch-zoom-delta");
                ujj ujjVar4 = pair10 != null ? new ujj((Value) pair10.c) : ujj.b;
                Pair pair11 = (Pair) linkedHashMap.get("tile-cache-budget");
                ksy ksyVar = pair11 != null ? new ksy((Value) pair11.c) : ksy.b;
                Pair pair12 = (Pair) linkedHashMap.get("minimum-tile-update-interval");
                rl9 rl9Var = pair12 != null ? new rl9((Value) pair12.c) : rl9.b;
                Pair pair13 = (Pair) linkedHashMap.get("max-overscale-factor-for-parent-tiles");
                ujj ujjVar5 = pair13 != null ? new ujj((Value) pair13.c) : ujj.b;
                Pair pair14 = (Pair) linkedHashMap.get("tile-requests-delay");
                rl9 rl9Var2 = pair14 != null ? new rl9((Value) pair14.c) : rl9.b;
                Pair pair15 = (Pair) linkedHashMap.get("tile-network-requests-delay");
                return new wxr(str, linkedHashMap, jdxVar, cdxVar, ml9Var, ujjVar, ujjVar2, ujjVar3, bxuVar, jdxVar2, lg3Var, ujjVar4, ksyVar, rl9Var, ujjVar5, rl9Var2, pair15 != null ? new rl9((Value) pair15.c) : rl9.b);
            case 1:
                wys wysVar = (wys) obj;
                wysVar.getClass();
                return Boolean.valueOf(!(wysVar.a.get() != null));
            case 2:
                return Integer.valueOf(((cyu) obj).b);
            case 3:
                return Integer.valueOf(((cyu) obj).c.b());
            case 4:
                CorruptionException corruptionException = (CorruptionException) obj;
                corruptionException.getClass();
                Log.w("FirebaseSessionsRepo", "CorruptionException in sessions DataStore in " + q6c.i() + CoreConstants.DOT, corruptionException);
                return new ghl(true);
            case 5:
                ((x0i) obj).getClass();
                return Float.valueOf(Float.MAX_VALUE);
            case 6:
                TerrainState$Holder terrainState$Holder = (TerrainState$Holder) obj;
                terrainState$Holder.getClass();
                SourceState$Holder sourceState$Holder2 = terrainState$Holder.b;
                Map map = terrainState$Holder.c;
                if (sourceState$Holder2 != null) {
                    fzq fzqVar = lxr.B;
                    lxrVar = (lxr) zoa.L.invoke(sourceState$Holder2);
                } else {
                    lxrVar = null;
                }
                mhy mhyVar = new mhy(lxrVar, map, terrainState$Holder.d);
                Value value = (Value) map.get("exaggeration");
                rl9 rl9Var3 = value != null ? new rl9(value) : rl9.b;
                Value value2 = (Value) map.get("exaggeration-transition");
                return new khy(mhyVar, rl9Var3, value2 != null ? new op00(value2) : op00.b);
            case 7:
                return Unit.a;
            case 8:
                SourceState$Holder sourceState$Holder3 = (SourceState$Holder) obj;
                sourceState$Holder3.getClass();
                String str2 = sourceState$Holder3.b;
                LinkedHashMap linkedHashMap2 = sourceState$Holder3.c;
                Pair pair16 = (Pair) linkedHashMap2.get(RtspHeaders.Values.URL);
                jdx jdxVar3 = pair16 != null ? new jdx((Value) pair16.c) : jdx.b;
                Pair pair17 = (Pair) linkedHashMap2.get("tiles");
                cdx cdxVar2 = pair17 != null ? new cdx((Value) pair17.c) : cdx.b;
                Pair pair18 = (Pair) linkedHashMap2.get("bounds");
                ml9 ml9Var2 = pair18 != null ? new ml9((Value) pair18.c) : ml9.b;
                Pair pair19 = (Pair) linkedHashMap2.get("scheme");
                bxu bxuVar2 = pair19 != null ? new bxu((Value) pair19.c) : bxu.b;
                Pair pair20 = (Pair) linkedHashMap2.get("minzoom");
                ujj ujjVar6 = pair20 != null ? new ujj((Value) pair20.c) : ujj.b;
                Pair pair21 = (Pair) linkedHashMap2.get("maxzoom");
                ujj ujjVar7 = pair21 != null ? new ujj((Value) pair21.c) : ujj.b;
                Pair pair22 = (Pair) linkedHashMap2.get("attribution");
                jdx jdxVar4 = pair22 != null ? new jdx((Value) pair22.c) : jdx.b;
                Pair pair23 = (Pair) linkedHashMap2.get("promoteId");
                fjr fjrVar = pair23 != null ? new fjr((Value) pair23.c) : fjr.b;
                Pair pair24 = (Pair) linkedHashMap2.get("volatile");
                lg3 lg3Var2 = pair24 != null ? new lg3((Value) pair24.c) : lg3.b;
                Pair pair25 = (Pair) linkedHashMap2.get("prefetch-zoom-delta");
                ujj ujjVar8 = pair25 != null ? new ujj((Value) pair25.c) : ujj.b;
                Pair pair26 = (Pair) linkedHashMap2.get("tile-cache-budget");
                ksy ksyVar2 = pair26 != null ? new ksy((Value) pair26.c) : ksy.b;
                Pair pair27 = (Pair) linkedHashMap2.get("minimum-tile-update-interval");
                rl9 rl9Var4 = pair27 != null ? new rl9((Value) pair27.c) : rl9.b;
                Pair pair28 = (Pair) linkedHashMap2.get("max-overscale-factor-for-parent-tiles");
                ujj ujjVar9 = pair28 != null ? new ujj((Value) pair28.c) : ujj.b;
                Pair pair29 = (Pair) linkedHashMap2.get("tile-requests-delay");
                rl9 rl9Var5 = pair29 != null ? new rl9((Value) pair29.c) : rl9.b;
                Pair pair30 = (Pair) linkedHashMap2.get("tile-network-requests-delay");
                return new ud20(str2, linkedHashMap2, jdxVar3, cdxVar2, ml9Var2, bxuVar2, ujjVar6, ujjVar7, jdxVar4, fjrVar, lg3Var2, ujjVar8, ksyVar2, rl9Var4, ujjVar9, rl9Var5, pair30 != null ? new rl9((Value) pair30.c) : rl9.b);
            case 9:
                String str3 = (String) obj;
                str3.getClass();
                if (str3.length() <= 0) {
                    return str3;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str3.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str3.substring(1));
                return sb.toString();
            case 10:
                zgj zgjVar = (zgj) obj;
                zgjVar.getClass();
                ArrayList arrayList = new ArrayList();
                if (syi.J("androidx.compose.ui.node.Owner", null) && syi.J("com.amplitude.android.internal.locators.ComposeViewTargetLocator", null)) {
                    arrayList.add(new ComposeViewTargetLocator(zgjVar));
                }
                arrayList.add(new ua1());
                return arrayList;
            case 11:
                n76 n76Var = (n76) obj;
                n76Var.getClass();
                return n76Var.getClass().getSimpleName();
            case 12:
                ((Number) obj).intValue();
                return Unit.a;
            case 13:
                StackTraceElement stackTraceElement = (StackTraceElement) obj;
                String fileName = stackTraceElement.getFileName();
                int lineNumber = stackTraceElement.getLineNumber();
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fileName);
                sb2.append(ServerSentEventKt.COLON);
                sb2.append(lineNumber);
                sb2.append(ServerSentEventKt.SPACE);
                sb2.append(className);
                return u.p(sb2, ".", methodName);
            case 14:
                String str4 = (String) obj;
                str4.getClass();
                si30 si30Var = si30.a;
                si30.c("Survey resume after in-app browser: ".concat(str4), str4.equals("resumed") ? ezw.INFO : ezw.WARNING, 0, 4);
                return Unit.a;
            case 15:
                ((Plugin) obj).getClass();
                return Unit.a;
            case 16:
                ((Plugin) obj).getClass();
                return Unit.a;
            case 17:
                ((Plugin) obj).getClass();
                return Unit.a;
            case 18:
                ((vje) obj).getClass();
                return Unit.a;
            case 19:
                ((vje) obj).getClass();
                return Unit.a;
            case 20:
                return new uug((((long) 0) << 32) | (((long) ((int) (((uug) obj).a & 4294967295L))) & 4294967295L));
            case 21:
                return new uug((((long) 0) << 32) | (((long) ((int) (((uug) obj).a & 4294967295L))) & 4294967295L));
            case 22:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                k kVarT = k.t(bArr);
                Parcelable.Creator<ErrorStatus> creator = ErrorStatus.CREATOR;
                return doj.z(kVarT.p(), kVarT.r() ? kVarT.q() : null);
            case 23:
                ((p1g) obj).getClass();
                return Boolean.TRUE;
            case 24:
                byte[] bArr2 = (byte[]) obj;
                bArr2.getClass();
                zvg zvgVarQ = s.s(bArr2).q();
                zvgVarQ.getClass();
                return new InsertDataResponse(zvgVarQ);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((fkw) obj).getClass();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                byte[] bArr3 = (byte[]) obj;
                bArr3.getClass();
                return new Permission(p.r(bArr3));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                byte[] bArr4 = (byte[]) obj;
                bArr4.getClass();
                q qVarU = q.u(bArr4);
                String strP = qVarU.p();
                strP.getClass();
                return new RequestContext(strP, qVarU.s(), qVarU.r(), qVarU.q());
            default:
                byte[] bArr5 = (byte[]) obj;
                bArr5.getClass();
                zvg zvgVarQ2 = r.s(bArr5).q();
                zvgVarQ2.getClass();
                return new UpsertDataRequest(zvgVarQ2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vxr(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vxr(byte b) {
        super(1);
        this.h = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vxr(Object obj, byte b) {
        super(1);
        this.h = b;
    }
}
