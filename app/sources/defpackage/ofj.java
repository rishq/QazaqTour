package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.app.AllTrailsApplication;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ofj implements sg5, g, oqw, mc20, nup, i42, l42, cp2 {
    public static ofj c;
    public static u1s f;
    public static ofj s;
    public final /* synthetic */ byte b;
    public static final yg1 d = new yg1();
    public static final ofj e = new ofj(2);
    public static final yh6 g = new yh6(0);
    public static final yh6 h = new yh6(3);
    public static final yh6 i = new yh6(2);
    public static final yh6 j = new yh6(4);
    public static final l5d k = new l5d();
    public static final yh6 l = new yh6(1);
    public static final ofj m = new ofj(4);
    public static final ofj n = new ofj(5);
    public static final ofj o = new ofj(6);
    public static final ofj p = new ofj(7);
    public static final ofj q = new ofj(9);
    public static final ofj r = new ofj(10);
    public static final /* synthetic */ ofj t = new ofj(11);
    public static final ofj u = new ofj(12);
    public static final ofj v = new ofj(HttpConstants.CR);
    public static final ofj w = new ofj(15);
    public static final ofj x = new ofj(16);
    public static final ofj y = new ofj(18);
    public static final ofj z = new ofj(19);
    public static final ea20 A = new ea20();
    public static final /* synthetic */ ofj B = new ofj(21);

    public /* synthetic */ ofj(byte b) {
        this.b = b;
    }

    public static rci B(List list) {
        return new rci(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 0);
    }

    public static rci C(Pair[] pairArr) {
        return G((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static final u1s D(Context context) {
        u1s u1sVar = f;
        if (u1sVar != null) {
            return u1sVar;
        }
        synchronized (e) {
            try {
                u1s u1sVar2 = f;
                if (u1sVar2 != null) {
                    return u1sVar2;
                }
                Context applicationContext = context.getApplicationContext();
                AllTrailsApplication allTrailsApplication = applicationContext instanceof AllTrailsApplication ? (AllTrailsApplication) applicationContext : null;
                u1s u1sVarB = allTrailsApplication != null ? allTrailsApplication.h : oy2.B(context);
                f = u1sVarB;
                return u1sVarB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static vie E(vie... vieVarArr) {
        pv3 pv3Var = new pv3(0.0d, 0.0d, 0.0d);
        for (vie vieVar : vieVarArr) {
            double radians = Math.toRadians(vieVar.b);
            double radians2 = Math.toRadians(vieVar.c);
            pv3Var = pv3Var.d(new pv3(Math.cos(radians) * Math.cos(radians2), Math.cos(radians) * Math.sin(radians2), Math.sin(radians)));
        }
        return new vie((Math.atan2(pv3Var.c(), Math.sqrt((pv3Var.b() * pv3Var.b()) + (pv3Var.a() * pv3Var.a()))) * 180.0d) / 3.141592653589793d, (Math.atan2(pv3Var.b(), pv3Var.a()) * 180.0d) / 3.141592653589793d, (n3l) null);
    }

    public static rci G(Pair[] pairArr, long j2, long j3) {
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            vz4 vz4Var = (vz4) pair.c;
            long j4 = vz4Var.a;
            arrayList.add(vz4Var);
        }
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair2 : pairArr) {
            arrayList2.add(Float.valueOf(((Number) pair2.b).floatValue()));
        }
        return new rci(arrayList, arrayList2, j2, j3, 0);
    }

    public static rci H(Pair[] pairArr, long j2, long j3, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        if ((i2 & 4) != 0) {
            j3 = 9187343241974906880L;
        }
        return G(pairArr, j2, j3);
    }

    public static mr8 I(long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, rk5 rk5Var, int i2) {
        long jC;
        long jC2;
        long jD;
        long jB;
        double d2;
        long jC3;
        long jC4;
        long jC5;
        long jB2;
        if ((i2 & 1) != 0) {
            wce wceVar = (wce) rk5Var;
            jC = vz4.c(((vz4) wceVar.n(wa6.a)).a, ((Number) wceVar.n(ka6.a)).floatValue());
        } else {
            jC = j2;
        }
        if ((i2 & 2) != 0) {
            wce wceVar2 = (wce) rk5Var;
            long j11 = ((vz4) wceVar2.n(wa6.a)).a;
            if (((t05) wceVar2.n(u05.a)).g()) {
                uq50.R(j11);
            } else {
                uq50.R(j11);
            }
            jC2 = vz4.c(jC, 0.38f);
        } else {
            jC2 = j3;
        }
        long j12 = (i2 & 4) != 0 ? vz4.i : j4;
        if ((i2 & 8) != 0) {
            jD = ((t05) ((wce) rk5Var).n(u05.a)).d();
        } else {
            jD = j5;
        }
        if ((i2 & 16) != 0) {
            jB = ((t05) ((wce) rk5Var).n(u05.a)).b();
        } else {
            jB = j6;
        }
        if ((i2 & 32) != 0) {
            bx9 bx9Var = u05.a;
            wce wceVar3 = (wce) rk5Var;
            long jD2 = ((t05) wceVar3.n(bx9Var)).d();
            d2 = 0.5d;
            long j13 = ((vz4) wceVar3.n(wa6.a)).a;
            jC3 = vz4.c(jD2, (!((t05) wceVar3.n(bx9Var)).g() ? ((double) uq50.R(j13)) < 0.5d : ((double) uq50.R(j13)) > 0.5d) ? 0.87f : 1.0f);
        } else {
            d2 = 0.5d;
            jC3 = j7;
        }
        if ((i2 & 64) != 0) {
            bx9 bx9Var2 = u05.a;
            wce wceVar4 = (wce) rk5Var;
            long jC6 = ((t05) wceVar4.n(bx9Var2)).c();
            long j14 = ((vz4) wceVar4.n(wa6.a)).a;
            if (((t05) wceVar4.n(bx9Var2)).g()) {
                uq50.R(j14);
            } else {
                uq50.R(j14);
            }
            jC4 = vz4.c(jC6, 0.38f);
        } else {
            jC4 = j8;
        }
        if ((i2 & 128) != 0) {
            wce wceVar5 = (wce) rk5Var;
            long j15 = ((vz4) wceVar5.n(wa6.a)).a;
            if (((t05) wceVar5.n(u05.a)).g()) {
                uq50.R(j15);
            } else {
                uq50.R(j15);
            }
            jC5 = vz4.c(jC4, 0.38f);
        } else {
            jC5 = j9;
        }
        if ((i2 & 256) != 0) {
            jB2 = ((t05) ((wce) rk5Var).n(u05.a)).b();
        } else {
            jB2 = j10;
        }
        bx9 bx9Var3 = u05.a;
        long j16 = jB2;
        long jC7 = vz4.c(((t05) ((wce) rk5Var).n(bx9Var3)).c(), 0.54f);
        bx9 bx9Var4 = wa6.a;
        long j17 = jC5;
        wce wceVar6 = (wce) rk5Var;
        long j18 = jC2;
        long j19 = ((vz4) wceVar6.n(bx9Var4)).a;
        if (((t05) wceVar6.n(bx9Var3)).g()) {
            uq50.R(j19);
        } else {
            uq50.R(j19);
        }
        long jC8 = vz4.c(jC7, 0.38f);
        long jC9 = vz4.c(((t05) ((wce) rk5Var).n(bx9Var3)).c(), 0.54f);
        wce wceVar7 = (wce) rk5Var;
        long j20 = ((vz4) wceVar7.n(bx9Var4)).a;
        if (((t05) wceVar7.n(bx9Var3)).g()) {
            uq50.R(j20);
        } else {
            uq50.R(j20);
        }
        long jC10 = vz4.c(jC9, 0.38f);
        long jB3 = ((t05) ((wce) rk5Var).n(bx9Var3)).b();
        wce wceVar8 = (wce) rk5Var;
        long jD3 = ((t05) wceVar8.n(bx9Var3)).d();
        long j21 = ((vz4) wceVar8.n(bx9Var4)).a;
        long jC11 = vz4.c(jD3, (!((t05) wceVar8.n(bx9Var3)).g() ? ((double) uq50.R(j21)) < d2 : ((double) uq50.R(j21)) > d2) ? 0.87f : 1.0f);
        wce wceVar9 = (wce) rk5Var;
        long jC12 = ((t05) wceVar9.n(bx9Var3)).c();
        long j22 = ((vz4) wceVar9.n(bx9Var4)).a;
        long jC13 = vz4.c(jC12, (!((t05) wceVar9.n(bx9Var3)).g() ? ((double) uq50.R(j22)) < d2 : ((double) uq50.R(j22)) > d2) ? 0.6f : 0.74f);
        wce wceVar10 = (wce) rk5Var;
        long j23 = ((vz4) wceVar10.n(bx9Var4)).a;
        if (((t05) wceVar10.n(bx9Var3)).g()) {
            uq50.R(j23);
        } else {
            uq50.R(j23);
        }
        long jC14 = vz4.c(jC13, 0.38f);
        long jB4 = ((t05) ((wce) rk5Var).n(bx9Var3)).b();
        wce wceVar11 = (wce) rk5Var;
        long jC15 = ((t05) wceVar11.n(bx9Var3)).c();
        long j24 = ((vz4) wceVar11.n(bx9Var4)).a;
        long jC16 = vz4.c(jC15, (!((t05) wceVar11.n(bx9Var3)).g() ? ((double) uq50.R(j24)) < d2 : ((double) uq50.R(j24)) > d2) ? 0.6f : 0.74f);
        wce wceVar12 = (wce) rk5Var;
        long j25 = ((vz4) wceVar12.n(bx9Var4)).a;
        if (((t05) wceVar12.n(bx9Var3)).g()) {
            uq50.R(j25);
        } else {
            uq50.R(j25);
        }
        return new mr8(jC, j18, jD, jB, jC3, jC4, j16, j17, jC7, jC8, jC7, jC9, jC10, jB3, j12, jC11, jC13, jC14, jB4, jC16, vz4.c(jC16, 0.38f));
    }

    public static mr8 L(long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, rk5 rk5Var, int i2) {
        long jC;
        long jC2;
        long jC3;
        long jD;
        long jB;
        double d2;
        long jC4;
        long jC5;
        long jC6;
        if ((i2 & 1) != 0) {
            wce wceVar = (wce) rk5Var;
            jC = vz4.c(((vz4) wceVar.n(wa6.a)).a, ((Number) wceVar.n(ka6.a)).floatValue());
        } else {
            jC = j2;
        }
        if ((i2 & 2) != 0) {
            wce wceVar2 = (wce) rk5Var;
            long j10 = ((vz4) wceVar2.n(wa6.a)).a;
            if (((t05) wceVar2.n(u05.a)).g()) {
                uq50.R(j10);
            } else {
                uq50.R(j10);
            }
            jC2 = vz4.c(jC, 0.38f);
        } else {
            jC2 = j3;
        }
        if ((i2 & 4) != 0) {
            jC3 = vz4.c(((t05) ((wce) rk5Var).n(u05.a)).c(), 0.12f);
        } else {
            jC3 = j4;
        }
        if ((i2 & 8) != 0) {
            jD = ((t05) ((wce) rk5Var).n(u05.a)).d();
        } else {
            jD = j5;
        }
        if ((i2 & 16) != 0) {
            jB = ((t05) ((wce) rk5Var).n(u05.a)).b();
        } else {
            jB = j6;
        }
        if ((i2 & 32) != 0) {
            bx9 bx9Var = u05.a;
            wce wceVar3 = (wce) rk5Var;
            long jD2 = ((t05) wceVar3.n(bx9Var)).d();
            d2 = 0.5d;
            long j11 = ((vz4) wceVar3.n(wa6.a)).a;
            jC4 = vz4.c(jD2, (!((t05) wceVar3.n(bx9Var)).g() ? ((double) uq50.R(j11)) < 0.5d : ((double) uq50.R(j11)) > 0.5d) ? 0.87f : 1.0f);
        } else {
            d2 = 0.5d;
            jC4 = j7;
        }
        if ((i2 & 64) != 0) {
            jC5 = vz4.c(((t05) ((wce) rk5Var).n(u05.a)).c(), 0.42f);
        } else {
            jC5 = j8;
        }
        bx9 bx9Var2 = wa6.a;
        wce wceVar4 = (wce) rk5Var;
        long j12 = ((vz4) wceVar4.n(bx9Var2)).a;
        bx9 bx9Var3 = u05.a;
        if (((t05) wceVar4.n(bx9Var3)).g()) {
            uq50.R(j12);
        } else {
            uq50.R(j12);
        }
        long j13 = jC;
        long jC7 = vz4.c(jC5, 0.38f);
        long jB2 = ((t05) ((wce) rk5Var).n(bx9Var3)).b();
        long jC8 = vz4.c(((t05) ((wce) rk5Var).n(bx9Var3)).c(), 0.54f);
        wce wceVar5 = (wce) rk5Var;
        long j14 = jC2;
        long j15 = ((vz4) wceVar5.n(bx9Var2)).a;
        if (((t05) wceVar5.n(bx9Var3)).g()) {
            uq50.R(j15);
        } else {
            uq50.R(j15);
        }
        long jC9 = vz4.c(jC8, 0.38f);
        long jC10 = vz4.c(((t05) ((wce) rk5Var).n(bx9Var3)).c(), 0.54f);
        wce wceVar6 = (wce) rk5Var;
        long j16 = ((vz4) wceVar6.n(bx9Var2)).a;
        if (((t05) wceVar6.n(bx9Var3)).g()) {
            uq50.R(j16);
        } else {
            uq50.R(j16);
        }
        long jC11 = vz4.c(jC10, 0.38f);
        long jB3 = ((t05) ((wce) rk5Var).n(bx9Var3)).b();
        if ((i2 & 32768) != 0) {
            wce wceVar7 = (wce) rk5Var;
            long jD3 = ((t05) wceVar7.n(bx9Var3)).d();
            long j17 = ((vz4) wceVar7.n(bx9Var2)).a;
            jC6 = vz4.c(jD3, (!((t05) wceVar7.n(bx9Var3)).g() ? ((double) uq50.R(j17)) < d2 : ((double) uq50.R(j17)) > d2) ? 0.87f : 1.0f);
        } else {
            jC6 = j9;
        }
        wce wceVar8 = (wce) rk5Var;
        long jC12 = ((t05) wceVar8.n(bx9Var3)).c();
        long j18 = ((vz4) wceVar8.n(bx9Var2)).a;
        long jC13 = vz4.c(jC12, (!((t05) wceVar8.n(bx9Var3)).g() ? ((double) uq50.R(j18)) < d2 : ((double) uq50.R(j18)) > d2) ? 0.6f : 0.74f);
        wce wceVar9 = (wce) rk5Var;
        long j19 = ((vz4) wceVar9.n(bx9Var2)).a;
        if (((t05) wceVar9.n(bx9Var3)).g()) {
            uq50.R(j19);
        } else {
            uq50.R(j19);
        }
        long jC14 = vz4.c(jC13, 0.38f);
        long jB4 = ((t05) ((wce) rk5Var).n(bx9Var3)).b();
        wce wceVar10 = (wce) rk5Var;
        long jC15 = ((t05) wceVar10.n(bx9Var3)).c();
        long j20 = ((vz4) wceVar10.n(bx9Var2)).a;
        long jC16 = vz4.c(jC15, (!((t05) wceVar10.n(bx9Var3)).g() ? ((double) uq50.R(j20)) < d2 : ((double) uq50.R(j20)) > d2) ? 0.6f : 0.74f);
        wce wceVar11 = (wce) rk5Var;
        long j21 = ((vz4) wceVar11.n(bx9Var2)).a;
        if (((t05) wceVar11.n(bx9Var3)).g()) {
            uq50.R(j21);
        } else {
            uq50.R(j21);
        }
        return new mr8(j13, j14, jD, jB, jC4, jC5, jB2, jC7, jC8, jC9, jC8, jC10, jC11, jB3, jC3, jC6, jC13, jC14, jB4, jC16, vz4.c(jC16, 0.38f));
    }

    public static rci M(List list, float f2, float f3, int i2) {
        return new rci(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i2 & 2) != 0 ? 0.0f : f2)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i2 & 4) != 0 ? Float.POSITIVE_INFINITY : f3)) & 4294967295L), 0);
    }

    public static rci N(Pair[] pairArr, float f2, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f3 = Float.POSITIVE_INFINITY;
        }
        return G((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0101  */
    public static SpannableString t(List list, final Context context, Function1 function1, loc locVar, lox loxVar) {
        String str;
        Spanned spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        list.getClass();
        context.getClass();
        loxVar.getClass();
        List<gox> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (gox goxVar : list2) {
            if (goxVar != null) {
                if (goxVar instanceof eox) {
                    spannableStringBuilder = new SpannableString(((eox) goxVar).a);
                } else if (goxVar instanceof fox) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(((fox) goxVar).a());
                    spannableStringBuilder3.setSpan(new TextAppearanceSpan(context) { // from class: com.alltrails.alltrails.ui.contentlist.components.util.SubtitleBuilder$buildSecondaryText$1$1
                    }, 0, spannableStringBuilder3.length(), 17);
                    spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder3);
                } else {
                    if (goxVar instanceof box) {
                        box boxVar = (box) goxVar;
                        spannableStringBuilder2 = new SpannableStringBuilder(boxVar.a());
                        spannableStringBuilder2.setSpan(new uvw((byte) 2, boxVar, function1), 0, spannableStringBuilder2.length(), 17);
                        spannableStringBuilder2.setSpan(new TextAppearanceSpan(context) { // from class: com.alltrails.alltrails.ui.contentlist.components.util.SubtitleBuilder$buildClickableTrail$1$2
                        }, 0, spannableStringBuilder2.length(), 17);
                    } else {
                        byte b = 1;
                        if (goxVar instanceof aox) {
                            aox aoxVar = (aox) goxVar;
                            spannableStringBuilder2 = new SpannableStringBuilder(aoxVar.a());
                            spannableStringBuilder2.setSpan(new uvw(b, aoxVar, locVar), 0, spannableStringBuilder2.length(), 17);
                        } else if (goxVar instanceof cox) {
                            cox coxVar = (cox) goxVar;
                            spannableStringBuilder2 = new SpannableStringBuilder(coxVar.b());
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(coxVar.a()), 0, coxVar.b().length(), 17);
                        } else if (goxVar instanceof dox) {
                            dox doxVar = (dox) goxVar;
                            tvy tvyVar = new tvy(context, doxVar.b(), doxVar.a().intValue());
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(ServerSentEventKt.SPACE);
                            spannableStringBuilder4.setSpan(tvyVar, 0, 1, 17);
                            spannableStringBuilder = spannableStringBuilder4;
                        }
                    }
                    spannableStringBuilder = spannableStringBuilder2;
                }
                arrayList.add(spannableStringBuilder);
            }
            k530.a();
            return null;
        }
        Integer num = loxVar.a;
        if (num != null) {
            String string = context.getString(num.intValue());
            str = string;
            if (string == null) {
                str = "";
            }
        } else {
            str = "";
        }
        Integer num2 = loxVar.b;
        CharSequence charSequence = str;
        if (num2 != null) {
            final int iIntValue = num2.intValue();
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(str);
            spannableStringBuilder5.setSpan(new TextAppearanceSpan(context, iIntValue) { // from class: com.alltrails.alltrails.ui.contentlist.components.util.SubtitleBuilder$buildSeparator$1$1$1
            }, 0, str.length(), 17);
            charSequence = spannableStringBuilder5;
        }
        return waj.X(arrayList, charSequence);
    }

    public static /* synthetic */ SpannableString u(List list, Context context, Function1 function1, lox loxVar, int i2) {
        Integer num = null;
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        if ((i2 & 16) != 0) {
            loxVar = new lox(num, 3);
        }
        return t(list, context, function1, null, loxVar);
    }

    public static x9l w(x9l x9lVar) {
        fvd fvdVarF = w69.f(x9lVar);
        String str = v6h.a;
        evd evdVar = (evd) v6h.k.get(fvdVarF);
        if (evdVar == null) {
            i1f.w("Given class ", x9lVar, " is not a read-only collection");
            return null;
        }
        x9l x9lVarJ = y69.i(x9lVar).d().j(evdVar);
        x9lVarJ.getClass();
        return x9lVarJ;
    }

    public static hzq x(Function0 function0) {
        y9a y9aVar = y9a.b;
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(yn8.b.plus(ln1.f()));
        y9aVar.getClass();
        return new hzq(new hzq(new ca8(new fxc(new de1(function0, (byte) 16)), a.c(new oa0(y9aVar, null, HttpConstants.CR)), new ug5(), mj6VarJ)));
    }

    public boolean A(File file) {
        file.getClass();
        return file.exists();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0254  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119  */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x0178  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:97:0x0246  */
    public void F(final boolean z2, final boolean z3, final Function0 function0, final Function0 function1, final Function0 function2, o7l o7lVar, int i2, String str, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        Function0 function3;
        int i6;
        boolean z4;
        final o7l o7lVar2;
        final String str2;
        final int i7;
        f6s f6sVarE;
        String str3;
        l7l l7lVar;
        l7l l7lVar2;
        vuh vuhVar;
        int i8;
        e8g e8gVar;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objO0;
        fx8 fx8Var = fx8.r;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1959608813);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.i(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.i(z3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function3 = function0;
            i5 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function0;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar.j(function2) ? 16384 : 8192;
        }
        int i9 = 196608 | i5;
        int i10 = i4 & 64;
        if (i10 == 0) {
            if ((1572864 & i3) == 0) {
                i6 = i2;
                i9 |= wceVar.f(i6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((599187 & i9) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i9 & 1, z4)) {
                if (i10 != 0) {
                    i6 = 0;
                }
                if ((i4 & 128) != 0) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                l7lVar = l7l.b;
                if (z3) {
                    wceVar.F0(-1510272264);
                    if (z2) {
                        i8 = R.drawable.ic_denali_2d;
                    } else {
                        i8 = R.drawable.ic_denali_3d;
                    }
                    if (i6 > 0) {
                        e8gVar = new e8g(String.valueOf(i6));
                    } else {
                        e8gVar = null;
                    }
                    e8g e8gVar2 = e8gVar;
                    e0t e0tVar = e0t.j;
                    mx8 mx8Var = mx8.a;
                    f8g f8gVar = new f8g(fx8Var, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), function3, false, e8gVar2, 48);
                    w8g w8gVar = new w8g(i8);
                    String strD0 = uq50.d0(wceVar, R.string.toggle_2d_3d);
                    if ((i9 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((57344 & i9) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | z5 | ((i9 & 7168) == 2048);
                    objO0 = wceVar.o0();
                    if (z7 || objO0 == qk5.a) {
                        objO0 = new srh(z2, function2, function1, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    e0tVar.K(iz4.j(f8gVar, new f8g(w8gVar, "Toggle 2D/3D Perspective", strD0, (Function0) objO0, false, null, SyslogConstants.LOG_ALERT)), l7lVar, null, null, true, wceVar, ((i9 >> 12) & SyslogConstants.LOG_ALERT) | 24576, 12);
                    l7lVar2 = l7lVar;
                    wceVar.C();
                } else {
                    l7lVar2 = l7lVar;
                    wceVar.F0(-1508703571);
                    o7l o7lVarI = hzg.i(phw.r(phw.g(l7lVar2, 48.0f), 48.0f), pwt.a(50));
                    mx8 mx8Var2 = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarI, py8.d.d(wceVar), bb20.k);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.N());
                    q2q q2qVarP = wceVar.P();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var3 = mx8.a;
                    vlfVar.x(fx8Var, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), l7lVar2, false, null, null, null, function0, wceVar, ((i9 >> 6) & 7168) | ((i9 << 18) & 234881024), 240);
                    o7l o7lVarA = fk3.a.a(l7lVar2, jy9.e);
                    zfx.b.getClass();
                    e250.y(i6, (i9 >> 18) & 14, 0, wceVar, ut3.G0(o7lVarA, y29.D, y29.C));
                    wceVar.z();
                    wceVar.C();
                }
                o7lVar2 = l7lVar2;
                str2 = str3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                str2 = str;
            }
            i7 = i6;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: trh
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.F(z2, z3, function0, function1, function2, o7lVar2, i7, str2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i9 = 1769472 | i5;
        i6 = i2;
        if ((599187 & i9) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i9 & 1, z4)) {
            if (i10 != 0) {
                i6 = 0;
            }
            if ((i4 & 128) != 0) {
                str3 = "";
            } else {
                str3 = str;
            }
            l7lVar = l7l.b;
            if (z3) {
                wceVar.F0(-1510272264);
                if (z2) {
                    i8 = R.drawable.ic_denali_2d;
                } else {
                    i8 = R.drawable.ic_denali_3d;
                }
                if (i6 > 0) {
                    e8gVar = new e8g(String.valueOf(i6));
                } else {
                    e8gVar = null;
                }
                e8g e8gVar3 = e8gVar;
                e0t e0tVar2 = e0t.j;
                mx8 mx8Var4 = mx8.a;
                f8g f8gVar2 = new f8g(fx8Var, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), function3, false, e8gVar3, 48);
                w8g w8gVar2 = new w8g(i8);
                String strD1 = uq50.d0(wceVar, R.string.toggle_2d_3d);
                if ((i9 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((57344 & i9) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | z5 | ((i9 & 7168) == 2048);
                objO0 = wceVar.o0();
                if (z7) {
                    objO0 = new srh(z2, function2, function1, (byte) 0);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new srh(z2, function2, function1, (byte) 0);
                    wceVar.R0(objO0);
                }
                e0tVar2.K(iz4.j(f8gVar2, new f8g(w8gVar2, "Toggle 2D/3D Perspective", strD1, (Function0) objO0, false, null, SyslogConstants.LOG_ALERT)), l7lVar, null, null, true, wceVar, ((i9 >> 12) & SyslogConstants.LOG_ALERT) | 24576, 12);
                l7lVar2 = l7lVar;
                wceVar.C();
            } else {
                l7lVar2 = l7lVar;
                wceVar.F0(-1508703571);
                o7l o7lVarI2 = hzg.i(phw.r(phw.g(l7lVar2, 48.0f), 48.0f), pwt.a(50));
                mx8 mx8Var5 = zfx.a;
                o7l o7lVarN2 = yg8.n(o7lVarI2, py8.d.d(wceVar), bb20.k);
                mok mokVarC2 = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.N());
                q2q q2qVarP2 = wceVar.P();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                vlf vlfVar2 = vlf.j;
                mx8 mx8Var6 = mx8.a;
                vlfVar2.x(fx8Var, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), l7lVar2, false, null, null, null, function0, wceVar, ((i9 >> 6) & 7168) | ((i9 << 18) & 234881024), 240);
                o7l o7lVarA2 = fk3.a.a(l7lVar2, jy9.e);
                zfx.b.getClass();
                e250.y(i6, (i9 >> 18) & 14, 0, wceVar, ut3.G0(o7lVarA2, y29.D, y29.C));
                wceVar.z();
                wceVar.C();
            }
            o7lVar2 = l7lVar2;
            str2 = str3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            str2 = str;
        }
        i7 = i6;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: trh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.F(z2, z3, function0, function1, function2, o7lVar2, i7, str2, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public void J(File file, File file2) throws IOException {
        file.getClass();
        file2.getClass();
        y(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    public c82 K(File file) {
        file.getClass();
        try {
            Logger logger = t3o.a;
            return new c82(new FileOutputStream(file, false), new evy());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = t3o.a;
            return new c82(new FileOutputStream(file, false), new evy());
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x0133  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public void a(x8g x8gVar, e9g e9gVar, String str, o7l o7lVar, o8g o8gVar, ufx ufxVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean zJ;
        int i6;
        int i7;
        ufx ufxVar2;
        int i8;
        boolean z2;
        ufx ufxVar3;
        o8g o8gVar2;
        f6s f6sVarE;
        o7l o7lVar3;
        ee3 ee3Var;
        ufx ufxVar4;
        o8g o8gVar3 = o8gVar;
        x8gVar.getClass();
        e9gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-73082588);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(e9gVar) : wceVar.j(e9gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(str) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if ((32768 & i2) == 0) {
                    zJ = wceVar.h(o8gVar3);
                } else {
                    zJ = wceVar.j(o8gVar3);
                }
                if (zJ) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar.h(ufxVar2)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        o8gVar3 = m8g.Medium;
                    }
                    ee3Var = null;
                    if (i7 != 0) {
                        ufxVar4 = null;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    o7l o7lVarN = jq6.n(1.0f, phw.g(o7lVar3, o8gVar3.mo568getMeasurementD9Ej5fM()), true);
                    m8g m8gVar = m8g.ExtraLarge;
                    o7l o7lVarW = e78.w(phw.q(o7lVarN, m8gVar.mo568getMeasurementD9Ej5fM(), m8gVar.mo568getMeasurementD9Ej5fM(), 0.0f, 0.0f, 12));
                    int i10 = i4 >> 3;
                    reg regVarA = x8gVar.a(e9gVar, wceVar);
                    if (ufxVar4 == null) {
                        wceVar.F0(345795280);
                    } else {
                        wceVar.F0(345795281);
                        ee3Var = new ee3(ufxVar4.a(wceVar, 0).a, 5);
                    }
                    wceVar.C();
                    oo3.g(regVarA, str, o7lVarW, ee3Var, wceVar, i10 & SyslogConstants.LOG_ALERT, 56);
                    o7lVar2 = o7lVar3;
                    ufxVar3 = ufxVar4;
                } else {
                    wceVar.w0();
                    ufxVar3 = ufxVar2;
                }
                o8gVar2 = o8gVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new a97(this, x8gVar, e9gVar, str, o7lVar2, o8gVar2, ufxVar3, i2, i3);
                }
            }
            i4 |= 196608;
            ufxVar2 = ufxVar;
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    o8gVar3 = m8g.Medium;
                }
                ee3Var = null;
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                o7l o7lVarN2 = jq6.n(1.0f, phw.g(o7lVar3, o8gVar3.mo568getMeasurementD9Ej5fM()), true);
                m8g m8gVar2 = m8g.ExtraLarge;
                o7l o7lVarW2 = e78.w(phw.q(o7lVarN2, m8gVar2.mo568getMeasurementD9Ej5fM(), m8gVar2.mo568getMeasurementD9Ej5fM(), 0.0f, 0.0f, 12));
                int i11 = i4 >> 3;
                reg regVarA2 = x8gVar.a(e9gVar, wceVar);
                if (ufxVar4 == null) {
                    wceVar.F0(345795280);
                } else {
                    wceVar.F0(345795281);
                    ee3Var = new ee3(ufxVar4.a(wceVar, 0).a, 5);
                }
                wceVar.C();
                oo3.g(regVarA2, str, o7lVarW2, ee3Var, wceVar, i11 & SyslogConstants.LOG_ALERT, 56);
                o7lVar2 = o7lVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                ufxVar3 = ufxVar2;
            }
            o8gVar2 = o8gVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(this, x8gVar, e9gVar, str, o7lVar2, o8gVar2, ufxVar3, i2, i3);
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if ((32768 & i2) == 0) {
                zJ = wceVar.h(o8gVar3);
            } else {
                zJ = wceVar.j(o8gVar3);
            }
            if (zJ) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar.h(ufxVar2)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    o8gVar3 = m8g.Medium;
                }
                ee3Var = null;
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                o7l o7lVarN3 = jq6.n(1.0f, phw.g(o7lVar3, o8gVar3.mo568getMeasurementD9Ej5fM()), true);
                m8g m8gVar3 = m8g.ExtraLarge;
                o7l o7lVarW3 = e78.w(phw.q(o7lVarN3, m8gVar3.mo568getMeasurementD9Ej5fM(), m8gVar3.mo568getMeasurementD9Ej5fM(), 0.0f, 0.0f, 12));
                int i12 = i4 >> 3;
                reg regVarA3 = x8gVar.a(e9gVar, wceVar);
                if (ufxVar4 == null) {
                    wceVar.F0(345795280);
                } else {
                    wceVar.F0(345795281);
                    ee3Var = new ee3(ufxVar4.a(wceVar, 0).a, 5);
                }
                wceVar.C();
                oo3.g(regVarA3, str, o7lVarW3, ee3Var, wceVar, i12 & SyslogConstants.LOG_ALERT, 56);
                o7lVar2 = o7lVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                ufxVar3 = ufxVar2;
            }
            o8gVar2 = o8gVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(this, x8gVar, e9gVar, str, o7lVar2, o8gVar2, ufxVar3, i2, i3);
            }
        }
        i4 |= 196608;
        ufxVar2 = ufxVar;
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i9 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i5 != 0) {
                o8gVar3 = m8g.Medium;
            }
            ee3Var = null;
            if (i7 != 0) {
                ufxVar4 = null;
            } else {
                ufxVar4 = ufxVar2;
            }
            o7l o7lVarN4 = jq6.n(1.0f, phw.g(o7lVar3, o8gVar3.mo568getMeasurementD9Ej5fM()), true);
            m8g m8gVar4 = m8g.ExtraLarge;
            o7l o7lVarW4 = e78.w(phw.q(o7lVarN4, m8gVar4.mo568getMeasurementD9Ej5fM(), m8gVar4.mo568getMeasurementD9Ej5fM(), 0.0f, 0.0f, 12));
            int i13 = i4 >> 3;
            reg regVarA4 = x8gVar.a(e9gVar, wceVar);
            if (ufxVar4 == null) {
                wceVar.F0(345795280);
            } else {
                wceVar.F0(345795281);
                ee3Var = new ee3(ufxVar4.a(wceVar, 0).a, 5);
            }
            wceVar.C();
            oo3.g(regVarA4, str, o7lVarW4, ee3Var, wceVar, i13 & SyslogConstants.LOG_ALERT, 56);
            o7lVar2 = o7lVar3;
            ufxVar3 = ufxVar4;
        } else {
            wceVar.w0();
            ufxVar3 = ufxVar2;
        }
        o8gVar2 = o8gVar3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(this, x8gVar, e9gVar, str, o7lVar2, o8gVar2, ufxVar3, i2, i3);
        }
    }

    @Override // defpackage.cp2
    public void b(q0e q0eVar) {
        q0eVar.getClass();
        q0eVar.g("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        q0eVar.y("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }

    @Override // defpackage.i42, defpackage.l42
    public float c() {
        return 0.0f;
    }

    public void e(final boolean z2, final boolean z3, final lgl lglVar, final mr8 mr8Var, final rwv rwvVar, float f2, float f3, rk5 rk5Var, final int i2) {
        final float f4;
        final float f5;
        int i3;
        float f6;
        float f7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(943754022);
        int i4 = i2 | (wceVar.i(z2) ? 4 : 2) | (wceVar.i(z3) ? 32 : 16) | (wceVar.h(lglVar) ? 256 : 128) | (wceVar.h(mr8Var) ? 2048 : 1024) | (wceVar.h(rwvVar) ? 16384 : 8192) | 589824;
        if (wceVar.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                i3 = i4 & (-4128769);
                f6 = 2.0f;
                f7 = 1.0f;
            } else {
                wceVar.w0();
                i3 = i4 & (-4128769);
                f6 = f2;
                f7 = f3;
            }
            wceVar.x();
            ug3 ug3Var = (ug3) vbh.e(z2, z3, lglVar, mr8Var, f6, f7, wceVar, i3 & 8190).getValue();
            rj3.a(uq50.n(l7l.b, ug3Var.a, ug3Var.b, rwvVar), wceVar, 0);
            f4 = f6;
            f5 = f7;
        } else {
            wceVar.w0();
            f4 = f2;
            f5 = f3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z2, z3, lglVar, mr8Var, rwvVar, f4, f5, i2) { // from class: hky
                public final /* synthetic */ boolean c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ lgl e;
                public final /* synthetic */ mr8 f;
                public final /* synthetic */ rwv g;
                public final /* synthetic */ float h;
                public final /* synthetic */ float i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(12582913);
                    this.b.e(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.i42
    public void f(j39 j39Var, int i2, int[] iArr, huh huhVar, int[] iArr2) {
        if (huhVar == huh.Ltr) {
            al6.z0(i2, iArr, iArr2, false);
        } else {
            al6.z0(i2, iArr, iArr2, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x010e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0112  */
    /* JADX WARN: Code duplicated, block: B:90:0x011d  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public void g(cm60 cm60Var, String str, o7l o7lVar, o8g o8gVar, ufx ufxVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean zJ;
        int i6;
        int i7;
        ufx ufxVar2;
        int i8;
        ofj ofjVar;
        boolean z2;
        o8g o8gVar2;
        ufx ufxVar3;
        f6s f6sVarE;
        o7l o7lVar3;
        ufx ufxVar4;
        x8g w8gVar;
        int i9;
        o8g o8gVar3 = o8gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1483840577);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(cm60Var) : wceVar.j(cm60Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if ((i2 & 4096) == 0) {
                    zJ = wceVar.h(o8gVar3);
                } else {
                    zJ = wceVar.j(o8gVar3);
                }
                if (zJ) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar.h(ufxVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    ofjVar = this;
                    if (wceVar.h(ofjVar)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i9;
                } else {
                    ofjVar = this;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        o8gVar3 = m8g.Medium;
                    }
                    o8g o8gVar4 = o8gVar3;
                    if (i7 != 0) {
                        ufxVar4 = null;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    if (cm60Var instanceof k8g) {
                        w8gVar = ((k8g) cm60Var).V();
                    } else {
                        if (cm60Var instanceof l8g) {
                            k530.a();
                            return;
                        }
                        w8gVar = new w8g(((l8g) cm60Var).V());
                    }
                    int i11 = i4 << 3;
                    ofjVar.a(w8gVar, c9g.b, str, o7lVar3, o8gVar4, ufxVar4, wceVar, (i11 & 896) | 48 | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
                    o7lVar2 = o7lVar3;
                    o8gVar2 = o8gVar4;
                    ufxVar3 = ufxVar4;
                } else {
                    wceVar.w0();
                    o8gVar2 = o8gVar3;
                    ufxVar3 = ufxVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zr(this, cm60Var, str, o7lVar2, o8gVar2, ufxVar3, i2, i3, (byte) 6);
                }
            }
            i4 |= 24576;
            ufxVar2 = ufxVar;
            if ((196608 & i2) == 0) {
                ofjVar = this;
                if (wceVar.h(ofjVar)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            } else {
                ofjVar = this;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    o8gVar3 = m8g.Medium;
                }
                o8g o8gVar5 = o8gVar3;
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                if (cm60Var instanceof k8g) {
                    w8gVar = ((k8g) cm60Var).V();
                } else {
                    if (cm60Var instanceof l8g) {
                        k530.a();
                        return;
                    }
                    w8gVar = new w8g(((l8g) cm60Var).V());
                }
                int i12 = i4 << 3;
                ofjVar.a(w8gVar, c9g.b, str, o7lVar3, o8gVar5, ufxVar4, wceVar, (i12 & 896) | 48 | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016), 0);
                o7lVar2 = o7lVar3;
                o8gVar2 = o8gVar5;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o8gVar2 = o8gVar3;
                ufxVar3 = ufxVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, cm60Var, str, o7lVar2, o8gVar2, ufxVar3, i2, i3, (byte) 6);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if ((i2 & 4096) == 0) {
                zJ = wceVar.h(o8gVar3);
            } else {
                zJ = wceVar.j(o8gVar3);
            }
            if (zJ) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar.h(ufxVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((196608 & i2) == 0) {
                ofjVar = this;
                if (wceVar.h(ofjVar)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            } else {
                ofjVar = this;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    o8gVar3 = m8g.Medium;
                }
                o8g o8gVar6 = o8gVar3;
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                if (cm60Var instanceof k8g) {
                    w8gVar = ((k8g) cm60Var).V();
                } else {
                    if (cm60Var instanceof l8g) {
                        k530.a();
                        return;
                    }
                    w8gVar = new w8g(((l8g) cm60Var).V());
                }
                int i13 = i4 << 3;
                ofjVar.a(w8gVar, c9g.b, str, o7lVar3, o8gVar6, ufxVar4, wceVar, (i13 & 896) | 48 | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 0);
                o7lVar2 = o7lVar3;
                o8gVar2 = o8gVar6;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o8gVar2 = o8gVar3;
                ufxVar3 = ufxVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, cm60Var, str, o7lVar2, o8gVar2, ufxVar3, i2, i3, (byte) 6);
            }
        }
        i4 |= 24576;
        ufxVar2 = ufxVar;
        if ((196608 & i2) == 0) {
            ofjVar = this;
            if (wceVar.h(ofjVar)) {
                i9 = 131072;
            } else {
                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i9;
        } else {
            ofjVar = this;
        }
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i10 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i5 != 0) {
                o8gVar3 = m8g.Medium;
            }
            o8g o8gVar7 = o8gVar3;
            if (i7 != 0) {
                ufxVar4 = null;
            } else {
                ufxVar4 = ufxVar2;
            }
            if (cm60Var instanceof k8g) {
                w8gVar = ((k8g) cm60Var).V();
            } else {
                if (cm60Var instanceof l8g) {
                    k530.a();
                    return;
                }
                w8gVar = new w8g(((l8g) cm60Var).V());
            }
            int i14 = i4 << 3;
            ofjVar.a(w8gVar, c9g.b, str, o7lVar3, o8gVar7, ufxVar4, wceVar, (i14 & 896) | 48 | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0);
            o7lVar2 = o7lVar3;
            o8gVar2 = o8gVar7;
            ufxVar3 = ufxVar4;
        } else {
            wceVar.w0();
            o8gVar2 = o8gVar3;
            ufxVar3 = ufxVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, cm60Var, str, o7lVar2, o8gVar2, ufxVar3, i2, i3, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public void h(x8g x8gVar, String str, o7l o7lVar, m8g m8gVar, ufx ufxVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        ufx ufxVar2;
        int i8;
        boolean z2;
        o7l o7lVar3;
        ufx ufxVar3;
        m8g m8gVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        m8g m8gVar3;
        ufx ufxVar4;
        int i9;
        x8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1233050777);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (m8gVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = m8gVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar.h(ufxVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.h(this)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i10 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        m8gVar3 = m8g.Medium;
                    } else {
                        m8gVar3 = m8gVar;
                    }
                    if (i7 != 0) {
                        ufxVar4 = null;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    int i11 = (i4 & 14) | 48;
                    int i12 = i4 << 3;
                    a(x8gVar, a9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i11 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016), 0);
                    o7lVar3 = o7lVar4;
                    m8gVar2 = m8gVar3;
                    ufxVar3 = ufxVar4;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    m8gVar2 = m8gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 1);
                }
            }
            i4 |= 24576;
            ufxVar2 = ufxVar;
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    m8gVar3 = m8g.Medium;
                } else {
                    m8gVar3 = m8gVar;
                }
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                int i13 = (i4 & 14) | 48;
                int i14 = i4 << 3;
                a(x8gVar, a9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i13 | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0);
                o7lVar3 = o7lVar4;
                m8gVar2 = m8gVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                m8gVar2 = m8gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 1);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (m8gVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = m8gVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar.h(ufxVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    m8gVar3 = m8g.Medium;
                } else {
                    m8gVar3 = m8gVar;
                }
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                int i15 = (i4 & 14) | 48;
                int i16 = i4 << 3;
                a(x8gVar, a9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i15 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
                o7lVar3 = o7lVar4;
                m8gVar2 = m8gVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                m8gVar2 = m8gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 1);
            }
        }
        i4 |= 24576;
        ufxVar2 = ufxVar;
        if ((196608 & i2) == 0) {
            if (wceVar.h(this)) {
                i9 = 131072;
            } else {
                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i9;
        }
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i10 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                m8gVar3 = m8g.Medium;
            } else {
                m8gVar3 = m8gVar;
            }
            if (i7 != 0) {
                ufxVar4 = null;
            } else {
                ufxVar4 = ufxVar2;
            }
            int i17 = (i4 & 14) | 48;
            int i18 = i4 << 3;
            a(x8gVar, a9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i17 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (i18 & 3670016), 0);
            o7lVar3 = o7lVar4;
            m8gVar2 = m8gVar3;
            ufxVar3 = ufxVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            m8gVar2 = m8gVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 1);
        }
    }

    public void i(o7l o7lVar, m8g m8gVar, ufx ufxVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        x8g x8gVar = dx8.E;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1982827302);
        int i3 = i2 | (wceVar.h(x8gVar) ? 4 : 2) | 384 | (wceVar.h(ufxVar) ? 16384 : 8192) | (wceVar.h(this) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 14;
            int i5 = i3 << 3;
            int i6 = i4 | 28080 | (458752 & i5) | (i5 & 3670016);
            e9g e9gVar = b9g.b;
            o7l o7lVar3 = l7l.b;
            a(x8gVar, e9gVar, null, o7lVar3, m8gVar, ufxVar, wceVar, i6, 0);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) this, o7lVar2, (Object) m8gVar, (Object) ufxVar, i2, (byte) 2);
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(fa10.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0175  */
    /* JADX WARN: Code duplicated, block: B:102:0x0182  */
    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    public void k(final h0p h0pVar, o7l o7lVar, int i2, fzo fzoVar, izo izoVar, float f2, float f3, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        final o7l o7lVar2;
        final int i6;
        final fzo ezoVar;
        int i7;
        izo izoVar2;
        int i8;
        int i9;
        boolean z2;
        final float f4;
        final izo izoVar3;
        final float f5;
        f6s f6sVarE;
        int i10;
        hzo hzoVar;
        o7l o7lVar3;
        int iM;
        o7l o7lVar4;
        float f6;
        float f7;
        fzo fzoVar2;
        long jD;
        int i11;
        h0pVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-720301958);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    i6 = i2;
                    int i13 = wceVar.f(i6) ? 256 : 128;
                    i5 |= i13;
                } else {
                    i6 = i2;
                }
                i5 |= i13;
            } else {
                i6 = i2;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    ezoVar = fzoVar;
                    int i14 = wceVar.h(ezoVar) ? 2048 : 1024;
                    i5 |= i14;
                } else {
                    ezoVar = fzoVar;
                }
                i5 |= i14;
            } else {
                ezoVar = fzoVar;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    izoVar2 = izoVar;
                    if (wceVar.h(izoVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i5 |= i8;
                }
                i9 = i5 | 1769472;
                if ((12582912 & i3) == 0) {
                    if (wceVar.h(this)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i9 |= i11;
                }
                if ((4793491 & i9) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i9 & 1, z2)) {
                    wceVar.y0();
                    i10 = i3 & 1;
                    hzoVar = hzo.a;
                    if (i10 != 0 || wceVar.R()) {
                        if (i12 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if ((i4 & 4) != 0) {
                            iM = h0pVar.m();
                            i9 &= -897;
                        } else {
                            iM = i6;
                        }
                        if ((i4 & 8) != 0) {
                            i9 &= -7169;
                            ezoVar = new ezo(5);
                        }
                        if (i7 != 0) {
                            izoVar2 = hzoVar;
                        }
                        o7lVar4 = o7lVar3;
                        f6 = 8.0f;
                        f7 = 8.0f;
                        fzoVar2 = ezoVar;
                        i6 = iM;
                    } else {
                        wceVar.w0();
                        if ((i4 & 4) != 0) {
                            i9 &= -897;
                        }
                        if ((i4 & 8) != 0) {
                            i9 &= -7169;
                        }
                        f6 = f2;
                        f7 = f3;
                        o7lVar4 = o7lVar2;
                        fzoVar2 = ezoVar;
                    }
                    wceVar.x();
                    if (Intrinsics.f(izoVar2, hzoVar)) {
                        wceVar.F0(-720433302);
                        mx8 mx8Var = zfx.a;
                        jD = l29.d.d(wceVar);
                        wceVar.C();
                    } else if (Intrinsics.f(izoVar2, gzo.a)) {
                        wceVar.F0(-720435601);
                        wceVar.C();
                        k530.a();
                        return;
                    } else {
                        wceVar.F0(-720430806);
                        mx8 mx8Var2 = zfx.a;
                        jD = e19.d.d(wceVar);
                        wceVar.C();
                    }
                    long j2 = jD;
                    int i15 = i9 >> 3;
                    l(h0pVar, i6, fzoVar2, j2, vz4.c(j2, 0.4f), f6, f7, o7lVar4, wceVar, (i9 & 14) | (i15 & SyslogConstants.LOG_ALERT) | (i15 & 896) | (458752 & i9) | (3670016 & i9) | ((i9 << 18) & 29360128) | ((i9 << 3) & 234881024));
                    izoVar3 = izoVar2;
                    ezoVar = fzoVar2;
                    f5 = f6;
                    f4 = f7;
                    o7lVar2 = o7lVar4;
                } else {
                    wceVar.w0();
                    f4 = f3;
                    izoVar3 = izoVar2;
                    f5 = f2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: azo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.k(h0pVar, o7lVar2, i6, ezoVar, izoVar3, f5, f4, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 24576;
            izoVar2 = izoVar;
            i9 = i5 | 1769472;
            if ((12582912 & i3) == 0) {
                if (wceVar.h(this)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i9 |= i11;
            }
            if ((4793491 & i9) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i9 & 1, z2)) {
                wceVar.y0();
                i10 = i3 & 1;
                hzoVar = hzo.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        iM = h0pVar.m();
                        i9 &= -897;
                    } else {
                        iM = i6;
                    }
                    if ((i4 & 8) != 0) {
                        i9 &= -7169;
                        ezoVar = new ezo(5);
                    }
                    if (i7 != 0) {
                        izoVar2 = hzoVar;
                    }
                    o7lVar4 = o7lVar3;
                    f6 = 8.0f;
                    f7 = 8.0f;
                    fzoVar2 = ezoVar;
                    i6 = iM;
                } else {
                    if (i12 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        iM = h0pVar.m();
                        i9 &= -897;
                    } else {
                        iM = i6;
                    }
                    if ((i4 & 8) != 0) {
                        i9 &= -7169;
                        ezoVar = new ezo(5);
                    }
                    if (i7 != 0) {
                        izoVar2 = hzoVar;
                    }
                    o7lVar4 = o7lVar3;
                    f6 = 8.0f;
                    f7 = 8.0f;
                    fzoVar2 = ezoVar;
                    i6 = iM;
                }
                wceVar.x();
                if (Intrinsics.f(izoVar2, hzoVar)) {
                    wceVar.F0(-720433302);
                    mx8 mx8Var3 = zfx.a;
                    jD = l29.d.d(wceVar);
                    wceVar.C();
                } else if (Intrinsics.f(izoVar2, gzo.a)) {
                    wceVar.F0(-720435601);
                    wceVar.C();
                    k530.a();
                    return;
                } else {
                    wceVar.F0(-720430806);
                    mx8 mx8Var4 = zfx.a;
                    jD = e19.d.d(wceVar);
                    wceVar.C();
                }
                long j3 = jD;
                int i16 = i9 >> 3;
                l(h0pVar, i6, fzoVar2, j3, vz4.c(j3, 0.4f), f6, f7, o7lVar4, wceVar, (i9 & 14) | (i16 & SyslogConstants.LOG_ALERT) | (i16 & 896) | (458752 & i9) | (3670016 & i9) | ((i9 << 18) & 29360128) | ((i9 << 3) & 234881024));
                izoVar3 = izoVar2;
                ezoVar = fzoVar2;
                f5 = f6;
                f4 = f7;
                o7lVar2 = o7lVar4;
            } else {
                wceVar.w0();
                f4 = f3;
                izoVar3 = izoVar2;
                f5 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: azo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.k(h0pVar, o7lVar2, i6, ezoVar, izoVar3, f5, f4, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 48;
        o7lVar2 = o7lVar;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                i6 = i2;
                if (wceVar.f(i6)) {
                }
                i5 |= i13;
            } else {
                i6 = i2;
            }
            i5 |= i13;
        } else {
            i6 = i2;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                ezoVar = fzoVar;
                if (wceVar.h(ezoVar)) {
                }
                i5 |= i14;
            } else {
                ezoVar = fzoVar;
            }
            i5 |= i14;
        } else {
            ezoVar = fzoVar;
        }
        i7 = i4 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                izoVar2 = izoVar;
                if (wceVar.h(izoVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            i9 = i5 | 1769472;
            if ((12582912 & i3) == 0) {
                if (wceVar.h(this)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i9 |= i11;
            }
            if ((4793491 & i9) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i9 & 1, z2)) {
                wceVar.y0();
                i10 = i3 & 1;
                hzoVar = hzo.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        iM = h0pVar.m();
                        i9 &= -897;
                    } else {
                        iM = i6;
                    }
                    if ((i4 & 8) != 0) {
                        i9 &= -7169;
                        ezoVar = new ezo(5);
                    }
                    if (i7 != 0) {
                        izoVar2 = hzoVar;
                    }
                    o7lVar4 = o7lVar3;
                    f6 = 8.0f;
                    f7 = 8.0f;
                    fzoVar2 = ezoVar;
                    i6 = iM;
                } else {
                    if (i12 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        iM = h0pVar.m();
                        i9 &= -897;
                    } else {
                        iM = i6;
                    }
                    if ((i4 & 8) != 0) {
                        i9 &= -7169;
                        ezoVar = new ezo(5);
                    }
                    if (i7 != 0) {
                        izoVar2 = hzoVar;
                    }
                    o7lVar4 = o7lVar3;
                    f6 = 8.0f;
                    f7 = 8.0f;
                    fzoVar2 = ezoVar;
                    i6 = iM;
                }
                wceVar.x();
                if (Intrinsics.f(izoVar2, hzoVar)) {
                    wceVar.F0(-720433302);
                    mx8 mx8Var5 = zfx.a;
                    jD = l29.d.d(wceVar);
                    wceVar.C();
                } else if (Intrinsics.f(izoVar2, gzo.a)) {
                    wceVar.F0(-720435601);
                    wceVar.C();
                    k530.a();
                    return;
                } else {
                    wceVar.F0(-720430806);
                    mx8 mx8Var6 = zfx.a;
                    jD = e19.d.d(wceVar);
                    wceVar.C();
                }
                long j4 = jD;
                int i17 = i9 >> 3;
                l(h0pVar, i6, fzoVar2, j4, vz4.c(j4, 0.4f), f6, f7, o7lVar4, wceVar, (i9 & 14) | (i17 & SyslogConstants.LOG_ALERT) | (i17 & 896) | (458752 & i9) | (3670016 & i9) | ((i9 << 18) & 29360128) | ((i9 << 3) & 234881024));
                izoVar3 = izoVar2;
                ezoVar = fzoVar2;
                f5 = f6;
                f4 = f7;
                o7lVar2 = o7lVar4;
            } else {
                wceVar.w0();
                f4 = f3;
                izoVar3 = izoVar2;
                f5 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: azo
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.k(h0pVar, o7lVar2, i6, ezoVar, izoVar3, f5, f4, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 24576;
        izoVar2 = izoVar;
        i9 = i5 | 1769472;
        if ((12582912 & i3) == 0) {
            if (wceVar.h(this)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i9 |= i11;
        }
        if ((4793491 & i9) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i9 & 1, z2)) {
            wceVar.y0();
            i10 = i3 & 1;
            hzoVar = hzo.a;
            if (i10 != 0) {
                if (i12 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if ((i4 & 4) != 0) {
                    iM = h0pVar.m();
                    i9 &= -897;
                } else {
                    iM = i6;
                }
                if ((i4 & 8) != 0) {
                    i9 &= -7169;
                    ezoVar = new ezo(5);
                }
                if (i7 != 0) {
                    izoVar2 = hzoVar;
                }
                o7lVar4 = o7lVar3;
                f6 = 8.0f;
                f7 = 8.0f;
                fzoVar2 = ezoVar;
                i6 = iM;
            } else {
                if (i12 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if ((i4 & 4) != 0) {
                    iM = h0pVar.m();
                    i9 &= -897;
                } else {
                    iM = i6;
                }
                if ((i4 & 8) != 0) {
                    i9 &= -7169;
                    ezoVar = new ezo(5);
                }
                if (i7 != 0) {
                    izoVar2 = hzoVar;
                }
                o7lVar4 = o7lVar3;
                f6 = 8.0f;
                f7 = 8.0f;
                fzoVar2 = ezoVar;
                i6 = iM;
            }
            wceVar.x();
            if (Intrinsics.f(izoVar2, hzoVar)) {
                wceVar.F0(-720433302);
                mx8 mx8Var7 = zfx.a;
                jD = l29.d.d(wceVar);
                wceVar.C();
            } else if (Intrinsics.f(izoVar2, gzo.a)) {
                wceVar.F0(-720435601);
                wceVar.C();
                k530.a();
                return;
            } else {
                wceVar.F0(-720430806);
                mx8 mx8Var8 = zfx.a;
                jD = e19.d.d(wceVar);
                wceVar.C();
            }
            long j5 = jD;
            int i18 = i9 >> 3;
            l(h0pVar, i6, fzoVar2, j5, vz4.c(j5, 0.4f), f6, f7, o7lVar4, wceVar, (i9 & 14) | (i18 & SyslogConstants.LOG_ALERT) | (i18 & 896) | (458752 & i9) | (3670016 & i9) | ((i9 << 18) & 29360128) | ((i9 << 3) & 234881024));
            izoVar3 = izoVar2;
            ezoVar = fzoVar2;
            f5 = f6;
            f4 = f7;
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
            f4 = f3;
            izoVar3 = izoVar2;
            f5 = f2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: azo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.k(h0pVar, o7lVar2, i6, ezoVar, izoVar3, f5, f4, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public void l(final h0p h0pVar, final int i2, final fzo fzoVar, final long j2, final long j3, final float f2, final float f3, final o7l o7lVar, rk5 rk5Var, final int i3) {
        int i4;
        o7l o7lVar2;
        f6s f6sVarE;
        Function2 function2;
        final int iMin;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-769835280);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(fzoVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.g(j2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.g(j3) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i4 |= wceVar.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= wceVar.e(f3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i4 & 1, (i4 & 4793491) != 4793490)) {
            if (Intrinsics.f(fzoVar, dzo.a)) {
                iMin = i2;
            } else {
                if (!(fzoVar instanceof ezo)) {
                    k530.a();
                    return;
                }
                iMin = Math.min(((ezo) fzoVar).a(), i2);
            }
            if (iMin <= 1) {
                f6s f6sVarE2 = wceVar.E();
                if (f6sVarE2 == null) {
                    return;
                }
                final byte b = 0;
                f6sVarE = f6sVarE2;
                function2 = new Function2(this) { // from class: bzo
                    public final /* synthetic */ ofj c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        int i6 = i3;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i6 | 1);
                                this.c.l(h0pVar, i2, fzoVar, j2, j3, f2, f3, o7lVar, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(i6 | 1);
                                this.c.l(h0pVar, i2, fzoVar, j2, j3, f2, f3, o7lVar, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                o7lVar2 = o7lVar;
                final int i6 = iMin / 2;
                o7l o7lVarH0 = ut3.H0(e78.w(phw.o(o7lVar2, ((iMin + 2) * f3) + ((iMin + 1) * f2), f2)), f3, 0.0f, 2);
                boolean zF = ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576) | ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.f(i6) | wceVar.f(iMin) | wceVar.f(iMin) | ((57344 & i4) == 16384) | ((i4 & 7168) == 2048);
                Object objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    final int i7 = iMin;
                    i5 = 0;
                    Function1 function1 = new Function1() { // from class: czo
                        /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            float f4;
                            float f5;
                            int i8;
                            czo czoVar = this;
                            yr9 yr9Var = (yr9) obj;
                            yr9Var.getClass();
                            float fX0 = yr9Var.x0(f2);
                            float fX1 = yr9Var.x0(f3) + fX0;
                            h0p h0pVar2 = h0pVar;
                            float fD = h0pVar2.d.d() + h0pVar2.d.c();
                            int i9 = i2;
                            int i10 = i9 - 1;
                            float f6 = 0.0f;
                            float fC = ixr.c(fD, 0.0f, i10);
                            float f7 = fC - i6;
                            int i11 = iMin;
                            float fC2 = ixr.c(f7, 0.0f, i9 - i11);
                            double d2 = fC2;
                            int iFloor = ((int) Math.floor(d2)) - 1;
                            if (iFloor < 0) {
                                iFloor = 0;
                            }
                            int iCeil = ((int) Math.ceil(d2)) + i11;
                            int i12 = iCeil > i10 ? i10 : iCeil;
                            if (iFloor <= i12) {
                                while (true) {
                                    float f8 = iFloor;
                                    float fV = 1.0f;
                                    float fAbs = 1.0f - Math.abs(fC - f8);
                                    if (fAbs < f6) {
                                        fAbs = f6;
                                    }
                                    float fC3 = ixr.c(f8 - fC, f6, 1.0f) + (f8 - fC2);
                                    float f9 = iFloor == 0 ? 1.0f : 0.6666667f;
                                    float f10 = iFloor == i10 ? 1.0f : 0.6666667f;
                                    if (fC3 > -1.0f) {
                                        int i13 = i7;
                                        float f11 = i13;
                                        if (fC3 >= f11 + 1.0f) {
                                            fV = f6;
                                        } else if (fC3 < f6) {
                                            fV = p45.V(f6, f9, 1.0f + fC3);
                                        } else if (fC3 < 1.0f) {
                                            fV = p45.V(f9, 1.0f, fC3);
                                        } else if (fC3 > f11 - 1.0f) {
                                            fV = fC3 <= f11 ? p45.V(1.0f, f10, fC3 - (i13 - 1)) : p45.V(f10, f6, fC3 - f11);
                                        }
                                    } else {
                                        fV = f6;
                                    }
                                    if (fV > f6) {
                                        float f12 = fV * fX0;
                                        long jP = uq50.P(fAbs, j3, j2);
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) - f12) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(cy3.a(fX0, f12, 2.0f, fC3 * fX1))) << 32);
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (((long) Float.floatToRawIntBits((fAbs * fX1) + f12)) << 32);
                                        float f13 = f12 / 2.0f;
                                        i8 = iFloor;
                                        f4 = fC2;
                                        f5 = 0.0f;
                                        yr9Var = yr9Var;
                                        yr9.t0(yr9Var, jP, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (((long) Float.floatToRawIntBits(f13)) << 32), null, 0.0f, 240);
                                    } else {
                                        f4 = fC2;
                                        f5 = f6;
                                        i8 = iFloor;
                                    }
                                    if (i8 == i12) {
                                        break;
                                    }
                                    iFloor = i8 + 1;
                                    fC2 = f4;
                                    i12 = i12;
                                    fX0 = fX0;
                                    f6 = f5;
                                    czoVar = this;
                                }
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function1);
                    objO0 = function1;
                } else {
                    i5 = 0;
                }
                o41.a(i5, wceVar, o7lVarH0, (Function1) objO0);
            }
            f6sVarE.d = function2;
        }
        o7lVar2 = o7lVar;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            final o7l o7lVar3 = o7lVar2;
            function2 = new Function2(this) { // from class: bzo
                public final /* synthetic */ ofj c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    int i8 = i3;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i8 | 1);
                            this.c.l(h0pVar, i2, fzoVar, j2, j3, f2, f3, o7lVar3, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(i8 | 1);
                            this.c.l(h0pVar, i2, fzoVar, j2, j3, f2, f3, o7lVar3, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    @Override // defpackage.l42
    public void m(j39 j39Var, int i2, int[] iArr, int[] iArr2) {
        al6.z0(i2, iArr, iArr2, false);
    }

    @Override // defpackage.mc20
    public Object n(mah mahVar, float f2) {
        boolean z2 = mahVar.o() == lah.BEGIN_ARRAY;
        if (z2) {
            mahVar.a();
        }
        float fI = (float) mahVar.i();
        float fI2 = (float) mahVar.i();
        while (mahVar.g()) {
            mahVar.y();
        }
        if (z2) {
            mahVar.c();
        }
        return new huu((fI / 100.0f) * f2, (fI2 / 100.0f) * f2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public void o(x8g x8gVar, String str, o7l o7lVar, m8g m8gVar, ufx ufxVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        ufx ufxVar2;
        int i8;
        boolean z2;
        o7l o7lVar3;
        ufx ufxVar3;
        m8g m8gVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        m8g m8gVar3;
        ufx ufxVar4;
        int i9;
        x8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1511147042);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (m8gVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = m8gVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    ufxVar2 = ufxVar;
                    if (wceVar.h(ufxVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.h(this)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i4 & 1, z2)) {
                    if (i10 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        m8gVar3 = m8g.Medium;
                    } else {
                        m8gVar3 = m8gVar;
                    }
                    if (i7 != 0) {
                        ufxVar4 = null;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    int i11 = (i4 & 14) | 48;
                    int i12 = i4 << 3;
                    a(x8gVar, c9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i11 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016), 0);
                    o7lVar3 = o7lVar4;
                    m8gVar2 = m8gVar3;
                    ufxVar3 = ufxVar4;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    m8gVar2 = m8gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 0);
                }
            }
            i4 |= 24576;
            ufxVar2 = ufxVar;
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    m8gVar3 = m8g.Medium;
                } else {
                    m8gVar3 = m8gVar;
                }
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                int i13 = (i4 & 14) | 48;
                int i14 = i4 << 3;
                a(x8gVar, c9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i13 | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0);
                o7lVar3 = o7lVar4;
                m8gVar2 = m8gVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                m8gVar2 = m8gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 0);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (m8gVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = m8gVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                ufxVar2 = ufxVar;
                if (wceVar.h(ufxVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i9;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    m8gVar3 = m8g.Medium;
                } else {
                    m8gVar3 = m8gVar;
                }
                if (i7 != 0) {
                    ufxVar4 = null;
                } else {
                    ufxVar4 = ufxVar2;
                }
                int i15 = (i4 & 14) | 48;
                int i16 = i4 << 3;
                a(x8gVar, c9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i15 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
                o7lVar3 = o7lVar4;
                m8gVar2 = m8gVar3;
                ufxVar3 = ufxVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                m8gVar2 = m8gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 0);
            }
        }
        i4 |= 24576;
        ufxVar2 = ufxVar;
        if ((196608 & i2) == 0) {
            if (wceVar.h(this)) {
                i9 = 131072;
            } else {
                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i9;
        }
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i10 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                m8gVar3 = m8g.Medium;
            } else {
                m8gVar3 = m8gVar;
            }
            if (i7 != 0) {
                ufxVar4 = null;
            } else {
                ufxVar4 = ufxVar2;
            }
            int i17 = (i4 & 14) | 48;
            int i18 = i4 << 3;
            a(x8gVar, c9g.b, str, o7lVar4, m8gVar3, ufxVar4, wceVar, i17 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (i18 & 3670016), 0);
            o7lVar3 = o7lVar4;
            m8gVar2 = m8gVar3;
            ufxVar3 = ufxVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            m8gVar2 = m8gVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j8g(this, x8gVar, str, o7lVar3, m8gVar2, ufxVar3, i2, i3, (byte) 0);
        }
    }

    @Override // defpackage.oqw
    public boolean p(Object obj, Object obj2) {
        return obj == obj2;
    }

    public void q(final String str, final Function2 function2, final boolean z2, final boolean z3, final np20 np20Var, final lgl lglVar, final boolean z4, final Function2 function3, final Function2 function4, final rwv rwvVar, final mr8 mr8Var, aso asoVar, final gh5 gh5Var, rk5 rk5Var, final int i2) {
        int i3;
        Function2 function5;
        boolean z5;
        boolean z6;
        np20 np20Var2;
        wce wceVar;
        final aso asoVar2;
        aso csoVar;
        int i4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1154925202);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function5 = function2;
            i3 |= wceVar2.j(function5) ? 32 : 16;
        } else {
            function5 = function2;
        }
        if ((i2 & 384) == 0) {
            z5 = z2;
            i3 |= wceVar2.i(z5) ? 256 : 128;
        } else {
            z5 = z2;
        }
        if ((i2 & 3072) == 0) {
            z6 = z3;
            i3 |= wceVar2.i(z6) ? 2048 : 1024;
        } else {
            z6 = z3;
        }
        if ((i2 & 24576) == 0) {
            np20Var2 = np20Var;
            i3 |= wceVar2.h(np20Var2) ? 16384 : 8192;
        } else {
            np20Var2 = np20Var;
        }
        if ((i2 & 196608) == 0) {
            i3 |= wceVar2.h(lglVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar2.i(z4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar2.j(null) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= wceVar2.j(function3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar2.j(null) ? 536870912 : 268435456;
        }
        int i5 = 1024 | 221184 | (wceVar2.j(function4) ? 4 : 2) | (wceVar2.h(rwvVar) ? 32 : 16) | (wceVar2.h(mr8Var) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, ((306783379 & i3) == 306783378 && (74899 & i5) == 74898) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                csoVar = new cso(16.0f, 16.0f, 16.0f, 16.0f);
                i4 = i5 & (-7169);
            } else {
                wceVar2.w0();
                i4 = i5 & (-7169);
                csoVar = asoVar;
            }
            wceVar2.x();
            uly ulyVar = uly.Outlined;
            int i6 = i3 << 3;
            int i7 = i3 >> 9;
            int i8 = (i6 & 896) | (i6 & SyslogConstants.LOG_ALERT) | 6 | ((i3 >> 3) & 7168) | (i7 & 57344) | (i7 & 458752) | (i7 & 3670016) | ((i4 << 21) & 29360128) | ((i3 << 15) & 234881024) | ((i3 << 21) & 1879048192);
            int i9 = i4 << 6;
            wceVar = wceVar2;
            boolean z7 = z6;
            np20 np20Var3 = np20Var2;
            a930.c(ulyVar, str, function5, np20Var3, function3, function4, z7, z5, z4, lglVar, csoVar, rwvVar, mr8Var, gh5Var, wceVar, i8, (i9 & 57344) | ((i3 >> 12) & SyslogConstants.LOG_ALERT) | ((i3 >> 18) & 14) | (i9 & 7168) | 196608);
            asoVar2 = csoVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            asoVar2 = asoVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gky
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.q(str, function2, z2, z3, np20Var, lglVar, z4, function3, function4, rwvVar, mr8Var, asoVar2, gh5Var, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public void r(x8g x8gVar, String str, o7l o7lVar, m8g m8gVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        boolean z2;
        o8g o8gVar;
        o7l o7lVar3;
        f6s f6sVarE;
        int i8;
        x8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2124744668);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (m8gVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = m8gVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i8;
            }
            if ((74899 & i7) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    o8gVar = m8g.Medium;
                } else {
                    o8gVar = m8gVar;
                }
                int i10 = (i7 & 14) | 48;
                int i11 = i7 << 3;
                a(x8gVar, d9g.b, str, o7lVar3, o8gVar, null, wceVar, i10 | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
            } else {
                wceVar.w0();
                o8gVar = m8gVar;
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 11, i2, i3, (Object) this, (Object) x8gVar, (Object) str, (Object) o7lVar3, (Object) o8gVar);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (m8gVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = m8gVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i4 | 24576;
        if ((196608 & i2) == 0) {
            if (wceVar.h(this)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 |= i8;
        }
        if ((74899 & i7) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i7 & 1, z2)) {
            if (i9 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i5 != 0) {
                o8gVar = m8g.Medium;
            } else {
                o8gVar = m8gVar;
            }
            int i12 = (i7 & 14) | 48;
            int i13 = i7 << 3;
            a(x8gVar, d9g.b, str, o7lVar3, o8gVar, null, wceVar, i12 | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 0);
        } else {
            wceVar.w0();
            o8gVar = m8gVar;
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 11, i2, i3, (Object) this, (Object) x8gVar, (Object) str, (Object) o7lVar3, (Object) o8gVar);
        }
    }

    public void s(String str, Function2 function2, boolean z2, boolean z3, np20 np20Var, lgl lglVar, Function2 function3, rwv rwvVar, mr8 mr8Var, aso asoVar, rk5 rk5Var, int i2) {
        int i3;
        boolean z4;
        boolean z5;
        np20 np20Var2;
        wce wceVar;
        aso asoVar2;
        int i4;
        aso csoVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2088762355);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z4 = z2;
            i3 |= wceVar2.i(z4) ? 256 : 128;
        } else {
            z4 = z2;
        }
        if ((i2 & 3072) == 0) {
            z5 = z3;
            i3 |= wceVar2.i(z5) ? 2048 : 1024;
        } else {
            z5 = z3;
        }
        if ((i2 & 24576) == 0) {
            np20Var2 = np20Var;
            i3 |= wceVar2.h(np20Var2) ? 16384 : 8192;
        } else {
            np20Var2 = np20Var;
        }
        if ((i2 & 196608) == 0) {
            i3 |= wceVar2.h(lglVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar2.i(false) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar2.j(null) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= wceVar2.j(function3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar2.j(null) ? 536870912 : 268435456;
        }
        int i5 = 24576 | (wceVar2.j(null) ? 4 : 2) | (wceVar2.h(rwvVar) ? 32 : 16) | (wceVar2.h(mr8Var) ? 256 : 128) | 1024;
        if (wceVar2.t0(i3 & 1, ((306783379 & i3) == 306783378 && (i5 & 9363) == 9362) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                i4 = i5 & (-7169);
                csoVar = new cso(16.0f, 16.0f, 16.0f, 16.0f);
            } else {
                wceVar2.w0();
                i4 = i5 & (-7169);
                csoVar = asoVar;
            }
            wceVar2.x();
            uly ulyVar = uly.Filled;
            int i6 = i3 << 3;
            int i7 = ((i3 >> 3) & 7168) | (i6 & SyslogConstants.LOG_ALERT) | 6 | (i6 & 896);
            int i8 = i3 >> 9;
            int i9 = i4 << 6;
            wceVar = wceVar2;
            np20 np20Var3 = np20Var2;
            a930.c(ulyVar, str, function2, np20Var3, function3, null, z5, z4, false, lglVar, csoVar, rwvVar, mr8Var, null, wceVar, i7 | (i8 & 57344) | (i8 & 458752) | (i8 & 3670016) | ((i4 << 21) & 29360128) | ((i3 << 15) & 234881024) | ((i3 << 21) & 1879048192), ((i3 >> 12) & SyslogConstants.LOG_ALERT) | ((i3 >> 18) & 14) | 196608 | (i9 & 7168) | (i9 & 57344));
            asoVar2 = csoVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            asoVar2 = asoVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new egm(this, str, function2, z2, z3, np20Var, lglVar, function3, rwvVar, mr8Var, asoVar2, i2);
        }
    }

    public String toString() {
        switch (this.b) {
            case 5:
                return "FileSystem.SYSTEM";
            case 12:
                return "coil.request.NullRequestData";
            case 15:
                return "ReferentialEqualityPolicy";
            case 19:
                return "TraceBasedExemplarFilter";
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "Arrangement#SpaceBetween";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.nup
    public Object v(ict ictVar) {
        return ((vv30) ictVar).c;
    }

    public void y(File file) throws IOException {
        file.getClass();
        if (file.delete() || !file.exists()) {
            return;
        }
        k530.n(rr4.i(file, "failed to delete "));
    }

    public void z(File file) throws IOException {
        file.getClass();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            k530.n(rr4.i(file, "not a readable directory: "));
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                z(file2);
            }
            if (!file2.delete()) {
                k530.n(rr4.i(file2, "failed to delete "));
                return;
            }
        }
    }
}
