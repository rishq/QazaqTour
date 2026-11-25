package defpackage;

import android.media.CamcorderProfile;
import androidx.compose.foundation.b;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.ImageContent;
import com.mapbox.maps.ImageStretches;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2l implements uff, ex7, m9i, x300, nfy, vs30, it60, gb30, uq3, yx3 {
    public static boolean c = false;
    public static final String m = "NoFile-LiveShareSyncTask";
    public static final s2l b = new s2l();
    public static final s2l d = new s2l();
    public static final s2l e = new s2l();
    public static final s2l f = new s2l();
    public static final /* synthetic */ s2l g = new s2l();
    public static final s2l h = new s2l();
    public static final s2l i = new s2l();
    public static final s2l j = new s2l();
    public static final s2l k = new s2l();
    public static final /* synthetic */ s2l l = new s2l();
    public static final s2l n = new s2l();
    public static final s2l o = new s2l();
    public static final c7o p = new c7o();
    public static final s2l q = new s2l();
    public static final s2l r = new s2l();
    public static final s2l s = new s2l();
    public static final s2l t = new s2l();
    public static final s2l u = new s2l();
    public static final s2l v = new s2l();
    public static final s2l w = new s2l();
    public static final s2l x = new s2l();

    public s2l(va0 va0Var) {
    }

    public static String[] A(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final void B() {
        if (qp6.a.contains(s2l.class)) {
            return;
        }
        try {
            try {
                y8c.c().execute(new n((byte) 14));
            } catch (Exception unused) {
                y8c y8cVar = y8c.a;
            }
        } catch (Throwable th) {
            qp6.a(s2l.class, th);
        }
    }

    public static LinkedHashSet C(String str, String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + CoreConstants.DOT + str2);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet D(String str, String... strArr) {
        str.getClass();
        return C("java/lang/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static LinkedHashSet E(String str, String... strArr) {
        return C("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static ImageContent G(rf00 rf00Var, float f2) {
        rf00Var.getClass();
        return new ImageContent(12.0f * f2, 7.0f * f2, 51.0f * f2, 22.0f * f2);
    }

    public static ArrayList H(List list, float f2) {
        list.getClass();
        List<Pair> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (Pair pair : list2) {
            arrayList.add(new ImageStretches(((Number) pair.b).floatValue() * f2, ((Number) pair.c).floatValue() * f2));
        }
        return arrayList;
    }

    public static o7l z(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVarI = hzg.i(phw.e(o7lVar, 1.0f), pwt.b(y29.l));
        boolean z = (((i2 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && ((wce) rk5Var).h(function0)) || (i2 & 48) == 32;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            objO0 = new aj(function0, (byte) 10);
            wceVar.R0(objO0);
        }
        o7l o7lVarC = b.c(o7lVarI, false, null, null, (Function0) objO0, 15);
        mx8 mx8Var = zfx.a;
        return yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k);
    }

    @Override // defpackage.x300
    public tfg F(w100 w100Var) {
        vei veiVarB = a.b();
        boolean z = w100Var.a;
        hel helVar = w100Var.c;
        boolean z2 = w100Var.b;
        if (z) {
            veiVarB.add(y000.a);
        } else {
            veiVarB.add(z000.a);
        }
        veiVarB.add(g100.a);
        zfx.b.getClass();
        veiVarB.add(new o100(y29.G));
        veiVarB.add(q100.a);
        veiVarB.add(h100.a);
        if (helVar instanceof ydl) {
            veiVarB.add(u000.a);
        }
        s000 s000Var = s000.AboutTheRoute;
        vei veiVarB2 = a.b();
        veiVarB2.add(m100.a);
        veiVarB2.add(p100.a);
        if (!z2) {
            veiVarB2.add(l100.a);
        }
        if (helVar instanceof gel) {
            veiVarB2.add(f100.a);
        }
        veiVarB2.add(j100.a);
        veiVarB2.add(r100.a);
        veiVarB2.add(new r000(isg.G(m000.a)));
        vei veiVarA = a.a(veiVarB2);
        boolean zIsEmpty = veiVarA.isEmpty();
        x000 x000Var = x000.a;
        if (!zIsEmpty) {
            veiVarB.add(x000Var);
            if (s000Var != null) {
                veiVarB.add(new t000(s000Var));
            }
            veiVarB.addAll(veiVarA);
        }
        veiVarB.add(new i000(0));
        s000 s000Var2 = s000.WeatherAndTrailConditions;
        vei veiVarB3 = a.b();
        if (!z2) {
            veiVarB3.add(v000.a);
        }
        vei veiVarA2 = a.a(veiVarB3);
        if (!veiVarA2.isEmpty()) {
            veiVarB.add(x000Var);
            if (s000Var2 != null) {
                veiVarB.add(new t000(s000Var2));
            }
            veiVarB.addAll(veiVarA2);
        }
        s000 s000Var3 = s000.PlanYourVisit;
        vei veiVarB4 = a.b();
        veiVarB4.add(t100.a);
        v30 v30Var = w100Var.f;
        if (v30Var != null) {
            veiVarB4.add(new i100(v30Var.a));
            veiVarB4.add(x000Var);
        }
        veiVarB4.add(e100.a);
        veiVarB4.add(c100.a);
        if (!z2) {
            if (w100Var.e) {
                veiVarB4.add(j000.a);
            } else {
                veiVarB4.add(w000.a);
            }
        }
        vei veiVarA3 = a.a(veiVarB4);
        if (!veiVarA3.isEmpty()) {
            veiVarB.add(x000Var);
            if (s000Var3 != null) {
                veiVarB.add(new t000(s000Var3));
            }
            veiVarB.addAll(veiVarA3);
        }
        veiVarB.add(new i000(1));
        vei veiVarB5 = a.b();
        veiVarB5.add(n100.a);
        vei veiVarA4 = a.a(veiVarB5);
        if (!veiVarA4.isEmpty()) {
            veiVarB.add(x000Var);
            veiVarB.addAll(veiVarA4);
        }
        return isg.c0(a.a(veiVarB));
    }

    @Override // defpackage.uq3
    public Object M(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // defpackage.uq3
    public Class a() {
        return ByteBuffer.class;
    }

    public void b(String str, ArrayList arrayList, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        vlf vlfVar = vlf.u;
        ka3 ka3Var = jy9.c;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1207402211);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(arrayList) : wceVar2.j(arrayList) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(this) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            pk5 pk5Var = qk5.a;
            if (str != null) {
                wceVar2.F0(-631282251);
                boolean z = (i3 & 896) == 256;
                Object objO0 = wceVar2.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new q0(function1, (byte) 26);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarZ = z(((i3 >> 6) & 896) | ((i3 >> 9) & 14), wceVar2, o7lVar, (Function0) objO0);
                mok mokVarC = rj3.c(ka3Var, false);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarZ);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                mx8 mx8Var = zfx.a;
                o29 o29Var = o29.d;
                uiy uiyVar = uiy.Size200;
                voy voyVarG = dpy.g(R.string.map_content_picker_map_associated_park, new apy(str));
                zfx.b.getClass();
                vlfVar.z(voyVarG, uiyVar, ut3.G0(l7lVar, y29.D, y29.E), o29Var, null, 0, 0, null, null, null, wceVar2, 48, 2032);
                wceVar = wceVar2;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                if (arrayList.isEmpty()) {
                    wceVar.F0(-629864993);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-630594702);
                    boolean z2 = (i3 & 896) == 256;
                    Object objO1 = wceVar.o0();
                    if (z2 || objO1 == pk5Var) {
                        objO1 = new q0(function1, (byte) 27);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarZ2 = z(((i3 >> 6) & 896) | ((i3 >> 9) & 14), wceVar, o7lVar, (Function0) objO1);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarZ2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, ik5.g);
                    h7z.f(wceVar, q2qVarP2, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF2, ik5.d);
                    mx8 mx8Var2 = zfx.a;
                    o29 o29Var2 = o29.d;
                    uiy uiyVar2 = uiy.Size200;
                    voy voyVarG2 = dpy.g(R.string.map_content_picker_map_associated_area, new apy(CollectionsKt.b0(arrayList, null, null, null, null, 63)));
                    zfx.b.getClass();
                    vlfVar.z(voyVarG2, uiyVar2, ut3.G0(l7lVar, y29.D, y29.E), o29Var2, null, 0, 0, null, null, null, wceVar, 48, 2032);
                    wceVar = wceVar;
                    wceVar.w(true);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) this, (Object) str, (Object) arrayList, (Object) function1, (Object) o7lVar, i2, (byte) 7);
        }
    }

    @Override // defpackage.yx3
    public CamcorderProfile c(int i2, int i3) {
        return CamcorderProfile.get(i2, i3);
    }

    @Override // defpackage.it60
    public boolean d(Class cls) {
        return dr60.class.isAssignableFrom(cls);
    }

    @Override // defpackage.m9i
    public boolean f() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v24, types: [fz8, tfx] */
    /* JADX WARN: Type inference failed for: r16v4, types: [rk5] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [bbt] */
    /* JADX WARN: Type inference failed for: r31v0, types: [cpy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r33v0, types: [cpy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v12, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v4, types: [tfx] */
    /* JADX WARN: Type inference failed for: r3v7, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v8, types: [wce] */
    /* JADX WARN: Type inference failed for: r6v5, types: [vlf] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r9v4, types: [ofj] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(Function0 function0, ufx ufxVar, cpy cpyVar, o7l o7lVar, cpy cpyVar2, fu9 fu9Var, boolean z, hu9 hu9Var, boolean z2, boolean z3, rk5 rk5Var, int i2, int i3, int i4) {
        int i5;
        ufx ufxVar2;
        boolean z4;
        int i6;
        hu9 hu9Var2;
        boolean z5;
        ?? r3;
        float f2;
        ?? r2;
        ufx ufxVar3;
        cbt cbtVar;
        bx8 bx8Var;
        int i7;
        o7l o7lVarY;
        ?? r8;
        ufx ufxVar4;
        boolean z6;
        ?? r4;
        o7l uvhVar;
        l29 l29Var = l29.d;
        function0.getClass();
        ?? r9 = (wce) rk5Var;
        r9.H0(412747730);
        if ((i2 & 6) == 0) {
            i5 = (r9.j(function0) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            ufxVar2 = ufxVar;
            i5 |= r9.h(ufxVar2) ? 32 : 16;
        } else {
            ufxVar2 = ufxVar;
        }
        if ((i2 & 384) == 0) {
            i5 |= r9.h(l29Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= r9.h(null) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= r9.h(cpyVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= r9.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i5 |= r9.h(cpyVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= r9.f(fu9Var == null ? -1 : fu9Var.ordinal()) ? 8388608 : 4194304;
        }
        int i8 = i4 & 256;
        if (i8 != 0) {
            i5 |= 100663296;
            z4 = z;
        } else {
            z4 = z;
            if ((i2 & 100663296) == 0) {
                i5 |= r9.i(z4) ? 67108864 : 33554432;
            }
        }
        if ((i2 & 805306368) == 0) {
            i5 |= r9.i(false) ? 536870912 : 268435456;
        }
        int i9 = i5;
        int i10 = i4 & 1024;
        if (i10 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (r9.f(hu9Var == null ? -1 : hu9Var.ordinal()) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= r9.i(z2) ? 32 : 16;
        }
        int i11 = i6;
        if ((i4 & 4096) != 0) {
            i11 |= 384;
        } else if ((i3 & 384) == 0) {
            i11 |= r9.h(null) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i11 |= r9.i(z3) ? 2048 : 1024;
        }
        if ((i4 & 16384) != 0) {
            i11 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i11 |= r9.f(-1) ? 16384 : 8192;
        }
        if (r9.t0(i9 & 1, ((i9 & 306783379) == 306783378 && (i11 & 9363) == 9362) ? false : true)) {
            boolean z7 = i8 != 0 ? true : z4;
            hu9 hu9Var3 = i10 != 0 ? hu9.Auto : hu9Var;
            Object objO0 = r9.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = u.d(r9);
            }
            lgl lglVar = (lgl) objO0;
            uhl uhlVarT = jq6.t(lglVar, r9, 6);
            uhl uhlVarO = e78.o(lglVar, r9);
            Object objO1 = r9.o0();
            if (objO1 == obj) {
                objO1 = new vmd();
                r9.R0(objO1);
            }
            vmd vmdVar = (vmd) objO1;
            viy textStyle = fu9Var.getTextStyle();
            boolean z8 = cpyVar2 == 0;
            r9.F0(-322695938);
            r9.w(false);
            r9.F0(1513613635);
            String strC = cpyVar.c(r9, (i9 >> 12) & 14);
            r9.w(false);
            int i12 = gu9.a[fu9Var.ordinal()];
            if (i12 == 1) {
                f2 = 10.0f;
            } else {
                if (i12 != 2 && i12 != 3) {
                    k530.a();
                    return;
                }
                f2 = 12.0f;
            }
            owt owtVarB = pwt.b(f2);
            if (!z7) {
                mx8 mx8Var = zfx.a;
                r2 = ey8.d;
            } else if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                mx8 mx8Var2 = zfx.a;
                r2 = qy8.d;
            } else {
                r2 = ufxVar2;
            }
            if (z7) {
                ufxVar3 = l29Var;
            } else {
                mx8 mx8Var3 = zfx.a;
                ufxVar3 = c29.d;
            }
            if (z7) {
                mx8 mx8Var4 = zfx.a;
                cbtVar = gz8.d;
            } else {
                mx8 mx8Var5 = zfx.a;
                cbtVar = dz8.d;
            }
            ?? r5 = cbtVar;
            if (z2) {
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                bx8Var = bx8.A;
            } else {
                zfx.a.getClass();
                mx8 mx8Var7 = mx8.a;
                bx8Var = bx8.x;
            }
            bx8 bx8Var2 = bx8Var;
            if (((Boolean) uhlVarT.getValue()).booleanValue() && z7) {
                r9.F0(-909899264);
                r9.F0(1210008382);
                zfx.b.getClass();
                y29 y29Var = y29.a;
                long jD = fz8.d.d(r9);
                o7lVar.getClass();
                o7lVarY = yg8.y(o7lVar, new z7l(1.5f, owtVarB, jD));
                i7 = 0;
                r9.w(false);
                r9.w(false);
            } else {
                i7 = 0;
                r9.F0(-909878525);
                r9.w(false);
                o7lVarY = o7lVar;
            }
            o7l o7lVarN = yg8.n(hzg.i(o41.x(p45.H(o7lVarY, vmdVar), lglVar, 1), owtVarB), r2.a(r9, i7).a, bb20.k);
            if (z3) {
                r9.F0(-909899264);
                r9.F0(-956821496);
                zfx.b.getClass();
                y29 y29Var2 = y29.a;
                o7lVarN = uq50.m(o7lVarN, 1.0f, r5.a(r9, 0).a, owtVarB);
                r9.w(false);
                r9.w(false);
            } else {
                r9.F0(-909878525);
                r9.w(false);
            }
            o7l o7lVar2 = o7lVarN;
            String strC2 = null;
            boolean z9 = z7;
            o7l o7lVarI = phw.i(b.a(o7lVar2, lglVar, null, z7, null, new put(6), function0), fu9Var.m420getMinHeightD9Ej5fM(), 0.0f, 2);
            hu9 hu9Var4 = hu9.Fill;
            if (hu9Var3 == hu9Var4 && !z8) {
                o7lVarI = phw.e(o7lVarI, 1.0f);
            }
            o7l o7lVarW = e78.w(o7lVarI);
            if (cpyVar2 == 0) {
                r9.F0(-319961986);
                r8 = 0;
            } else {
                r8 = 0;
                r9.F0(1513699299);
                strC2 = cpyVar2.c(r9, (i9 >> 18) & 14);
            }
            r9.w(r8);
            o7l o7lVarB = u2j.B(o7lVarW, new eu9(strC2), r9, r8);
            boolean zH = r9.h(strC);
            Object objO2 = r9.o0();
            if (zH || objO2 == obj) {
                objO2 = new uk(strC, (byte) 23);
                r9.R0(objO2);
            }
            o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO2);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(r9.T);
            q2q q2qVarP = r9.p();
            o7l o7lVarF = e78.F(r9, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            r9.J0();
            if (r9.S) {
                r9.o(vuhVar);
            } else {
                r9.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(r9, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(r9, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(r9, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(r9, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(r9, o7lVarF, wa1Var4);
            float fM422getPaddingVerticalD9Ej5fM = fu9Var.m422getPaddingVerticalD9Ej5fM();
            float fM421getPaddingHorizontalD9Ej5fM = fu9Var.m421getPaddingHorizontalD9Ej5fM();
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(l7lVar, fM421getPaddingHorizontalD9Ej5fM, fM422getPaddingVerticalD9Ej5fM);
            idu iduVarA = hdu.a(new j42(fu9Var.m419getContentSpacingD9Ej5fM(), true, new b31((byte) 25)), jy9.m, r9, 48);
            int iHashCode2 = Long.hashCode(r9.T);
            q2q q2qVarP2 = r9.p();
            o7l o7lVarF2 = e78.F(r9, o7lVarG0);
            r9.J0();
            if (r9.S) {
                r9.o(vuhVar);
            } else {
                r9.U0();
            }
            h7z.f(r9, iduVarA, wa1Var);
            h7z.f(r9, q2qVarP2, wa1Var2);
            u.A(iHashCode2, r9, wa1Var3, r9, qa0Var);
            h7z.f(r9, o7lVarF2, wa1Var4);
            r9.F0(-804911504);
            r9.w(false);
            if (z8) {
                ?? r6 = r9;
                ufxVar4 = ufxVar3;
                z6 = true;
                r6.F0(-804008442);
                r6.w(false);
                r4 = r6;
            } else {
                r9.F0(-804431840);
                ?? r7 = vlf.u;
                if (hu9Var3 == hu9Var4) {
                    uvhVar = new uvh(1.0f, true);
                    z6 = true;
                } else {
                    uvhVar = l7lVar;
                    z6 = true;
                }
                ufxVar4 = ufxVar3;
                r7.t(cpyVar2, textStyle, uvhVar, false, null, null, new uhy(5), ufxVar4, null, null, 2, 1, null, 0, r9, (i9 >> 18) & 14, 432, 26296);
                ?? r10 = r9;
                r10.w(false);
                r4 = r10;
            }
            ofj.p.a(bx8Var2, c9g.b, null, l7lVar, m8g.Small, ufxVar4, r4, 28080, 0);
            r4.w(z6);
            r4.w(z6);
            z5 = z9;
            hu9Var2 = hu9Var3;
            r3 = r4;
        } else {
            ?? r11 = r9;
            r11.w0();
            hu9Var2 = hu9Var;
            z5 = z4;
            r3 = r11;
        }
        f6s f6sVarE = r3.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qp3(this, function0, ufxVar, cpyVar, o7lVar, cpyVar2, fu9Var, z5, hu9Var2, z2, z3, i2, i3, i4);
        }
    }

    @Override // defpackage.nfy
    public String getName() {
        return "LogWriterPerformanceLogger";
    }

    @Override // defpackage.it60
    public nu60 h(Class cls) {
        if (!dr60.class.isAssignableFrom(cls)) {
            k530.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (nu60) dr60.e(cls.asSubclass(dr60.class)).c(3);
        } catch (Exception e2) {
            rbc.i("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0104  */
    /* JADX WARN: Code duplicated, block: B:74:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public void i(xje xjeVar, String str, ygk ygkVar, fjk fjkVar, lyc lycVar, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        Function1 function2;
        byte b2;
        boolean z;
        f6s f6sVarE;
        pk5 pk5Var;
        uex uexVarR;
        Object objO0;
        cyx cyxVar;
        Object objO1;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1578332025);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(xjeVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? wceVar.h(ygkVar) : wceVar.j(ygkVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? wceVar.h(fjkVar) : wceVar.j(fjkVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.h(lycVar) ? 16384 : 8192;
        }
        int i5 = i3 & 32;
        if (i5 == 0) {
            if ((196608 & i2) == 0) {
                function2 = function1;
                i4 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            b2 = 1;
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new byx(b2);
                        wceVar.R0(objO1);
                    }
                    function2 = (Function1) objO1;
                }
                wceVar.F0(1212919321);
                int i6 = i4;
                uexVarR = wgj.R(ygkVar.a, ygkVar.b, null, null, null, null, wceVar, 0, 124);
                wceVar.w(false);
                wceVar.G0(830656548);
                wceVar.G0(-492369756);
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new cyx();
                    wceVar.R0(objO0);
                }
                wceVar.w(false);
                cyxVar = (cyx) objO0;
                if (uexVarR != null) {
                    ((nqw) cyxVar.e).setValue(new peg(uexVarR));
                    cyxVar.b(ygkVar.c);
                    ((nqw) cyxVar.b).setValue(ygkVar.d);
                    ((nqw) cyxVar.d).setValue(ygkVar.e);
                    h9g h9gVar = ygkVar.g;
                    h9gVar.getClass();
                    ((nqw) cyxVar.o).setValue(h9gVar);
                    ((nqw) cyxVar.p).setValue(ygkVar.h);
                    ((nqw) cyxVar.g).setValue(new ml9(ygkVar.f));
                }
                if (fjkVar != null) {
                    f9j.p(cyxVar, fjkVar);
                }
                if (lycVar != null) {
                    ((nqw) cyxVar.U0).setValue(lycVar);
                }
                function2.invoke(cyxVar);
                Unit unit = Unit.a;
                e9j.z(xjeVar, str, cyxVar, wceVar, (i6 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(this, xjeVar, str, ygkVar, fjkVar, lycVar, function2, i2, i3, (byte) 4);
            }
        }
        i4 |= 196608;
        function2 = function1;
        b2 = 1;
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            pk5Var = qk5.a;
            if (i5 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new byx(b2);
                    wceVar.R0(objO1);
                }
                function2 = (Function1) objO1;
            }
            wceVar.F0(1212919321);
            int i7 = i4;
            uexVarR = wgj.R(ygkVar.a, ygkVar.b, null, null, null, null, wceVar, 0, 124);
            wceVar.w(false);
            wceVar.G0(830656548);
            wceVar.G0(-492369756);
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new cyx();
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            cyxVar = (cyx) objO0;
            if (uexVarR != null) {
                ((nqw) cyxVar.e).setValue(new peg(uexVarR));
                cyxVar.b(ygkVar.c);
                ((nqw) cyxVar.b).setValue(ygkVar.d);
                ((nqw) cyxVar.d).setValue(ygkVar.e);
                h9g h9gVar2 = ygkVar.g;
                h9gVar2.getClass();
                ((nqw) cyxVar.o).setValue(h9gVar2);
                ((nqw) cyxVar.p).setValue(ygkVar.h);
                ((nqw) cyxVar.g).setValue(new ml9(ygkVar.f));
            }
            if (fjkVar != null) {
                f9j.p(cyxVar, fjkVar);
            }
            if (lycVar != null) {
                ((nqw) cyxVar.U0).setValue(lycVar);
            }
            function2.invoke(cyxVar);
            Unit unit2 = Unit.a;
            e9j.z(xjeVar, str, cyxVar, wceVar, (i7 & SyslogConstants.LOG_ALERT) | 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(this, xjeVar, str, ygkVar, fjkVar, lycVar, function2, i2, i3, (byte) 4);
        }
    }

    public void j(tfg tfgVar, gh5 gh5Var, float f2, float f3, cso csoVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        py8 py8Var = py8.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1472169225);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(py8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(tfgVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.e(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.e(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.h(csoVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ta20.s(tfgVar, csoVar, f2, f3, null, wceVar, ((i3 >> 3) & 14) | ((i3 >> 12) & SyslogConstants.LOG_ALERT) | ((i3 << 6) & 896) | (i3 & 7168) | (57344 & i3));
            hza.i((i3 >> 6) & 14, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bo3(this, tfgVar, gh5Var, f2, f3, csoVar, o7lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        byte b2;
        char c2;
        int i2;
        int i3;
        int i4;
        ac3 ac3VarQ0;
        boolean z;
        int iAbs;
        int i5;
        ac3 ac3VarJ;
        int i6;
        int i7;
        LinkedList linkedListA;
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        naa naaVar = naa.CHARACTER_SET;
        if (enumMap.containsKey(naaVar)) {
            charsetForName = Charset.forName(enumMap.get(naaVar).toString());
        }
        naa naaVar2 = naa.ERROR_CORRECTION;
        int i8 = enumMap.containsKey(naaVar2) ? Integer.parseInt(enumMap.get(naaVar2).toString()) : 33;
        naa naaVar3 = naa.AZTEC_LAYERS;
        int i9 = enumMap.containsKey(naaVar3) ? Integer.parseInt(enumMap.get(naaVar3).toString()) : 0;
        if (l13Var != l13.AZTEC) {
            k530.l("Can only encode AZTEC, but got ".concat(String.valueOf(l13Var)));
            return null;
        }
        byte[] bytes = str.getBytes(charsetForName);
        int[] iArr = keh.e;
        List<u5x> listSingletonList = Collections.singletonList(u5x.e);
        int i10 = 0;
        while (true) {
            b2 = 1;
            int i11 = 4;
            int i12 = 2;
            c2 = '\n';
            i2 = 3;
            if (i10 >= bytes.length) {
                break;
            }
            int i13 = i10 + 1;
            byte b3 = i13 < bytes.length ? bytes[i13] : (byte) 0;
            byte b4 = bytes[i10];
            if (b4 != 13) {
                if (b4 != 44) {
                    if (b4 != 46) {
                        if (b4 == 58 && b3 == 32) {
                            i7 = 5;
                        } else {
                            i7 = 0;
                        }
                    } else if (b3 == 32) {
                        i7 = 3;
                    } else {
                        i7 = 0;
                    }
                } else if (b3 == 32) {
                    i7 = 4;
                } else {
                    i7 = 0;
                }
            } else if (b3 == 10) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            if (i7 > 0) {
                LinkedList linkedList = new LinkedList();
                for (u5x u5xVar : listSingletonList) {
                    u5x u5xVarB = u5xVar.b(i10);
                    linkedList.add(u5xVarB.d(4, i7));
                    if (u5xVar.a != 4) {
                        linkedList.add(u5xVarB.e(4, i7));
                    }
                    if (i7 == 3 || i7 == 4) {
                        linkedList.add(u5xVarB.d(2, 16 - i7).d(2, 1));
                    }
                    if (u5xVar.c > 0) {
                        linkedList.add(u5xVar.a(i10).a(i13));
                    }
                }
                linkedListA = wpf.a(linkedList);
                i10 = i13;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (u5x u5xVar2 : listSingletonList) {
                    char c3 = (char) (bytes[i10] & 255);
                    int[][] iArr2 = wpf.c;
                    int i14 = u5xVar2.a;
                    byte b5 = iArr2[i14][c3] > 0 ? b2 : (byte) 0;
                    u5x u5xVarB2 = null;
                    int i15 = 0;
                    while (i15 <= i11) {
                        int i16 = iArr2[i15][c3];
                        if (i16 > 0) {
                            if (u5xVarB2 == null) {
                                u5xVarB2 = u5xVar2.b(i10);
                            }
                            u5x u5xVar3 = u5xVarB2;
                            if (b5 == 0 || i15 == i14 || i15 == i12) {
                                linkedList2.add(u5xVar3.d(i15, i16));
                            }
                            if (b5 == 0 && wpf.d[i14][i15] >= 0) {
                                linkedList2.add(u5xVar3.e(i15, i16));
                            }
                            u5xVarB2 = u5xVar3;
                        }
                        i15++;
                        b2 = b2;
                        i11 = 4;
                        i12 = 2;
                    }
                    byte b6 = b2;
                    if (u5xVar2.c > 0 || iArr2[i14][c3] == 0) {
                        linkedList2.add(u5xVar2.a(i10));
                    }
                    b2 = b6;
                    i11 = 4;
                    i12 = 2;
                }
                linkedListA = wpf.a(linkedList2);
            }
            listSingletonList = linkedListA;
            i10++;
        }
        u5x u5xVar4 = (u5x) Collections.min(listSingletonList, new lff(b2));
        u5xVar4.getClass();
        LinkedList linkedList3 = new LinkedList();
        for (mxy mxyVar = u5xVar4.b(bytes.length).b; mxyVar != null; mxyVar = mxyVar.a) {
            linkedList3.addFirst(mxyVar);
        }
        ac3 ac3Var = new ac3();
        Iterator it = linkedList3.iterator();
        while (it.hasNext()) {
            ((mxy) it.next()).a(ac3Var, bytes);
        }
        int i17 = ac3Var.c;
        int iD = d6e.D(i17, i8, 100, 11);
        int i18 = i17 + iD;
        if (i9 != 0) {
            z = i9 < 0;
            iAbs = Math.abs(i9);
            if (iAbs > (z ? 4 : 32)) {
                k530.l(d6e.h(i9, "Illegal value ", " for layers"));
                return null;
            }
            i5 = ((z ? 88 : SyslogConstants.LOG_ALERT) + (iAbs << 4)) * iAbs;
            i4 = iArr[iAbs];
            int i19 = i5 - (i5 % i4);
            ac3VarQ0 = keh.q0(ac3Var, i4);
            int i20 = ac3VarQ0.c;
            if (iD + i20 > i19) {
                k530.l("Data to large for user specified layer");
                return null;
            }
            if (z && i20 > (i4 << 6)) {
                k530.l("Data to large for user specified layer");
                return null;
            }
        } else {
            ac3 ac3VarQ1 = null;
            int i21 = 0;
            int i22 = 0;
            while (true) {
                if (i21 > 32) {
                    k530.l("Data too large for an Aztec code");
                    return null;
                }
                boolean z2 = i21 <= i2;
                int i23 = z2 ? i21 + 1 : i21;
                int i24 = ((z2 ? 88 : SyslogConstants.LOG_ALERT) + (i23 << 4)) * i23;
                if (i18 <= i24) {
                    if (ac3VarQ1 == null || i22 != iArr[i23]) {
                        i3 = iArr[i23];
                        ac3VarQ1 = keh.q0(ac3Var, i3);
                    } else {
                        i3 = i22;
                    }
                    int i25 = i24 - (i24 % i3);
                    if ((!z2 || ac3VarQ1.c <= (i3 << 6)) && ac3VarQ1.c + iD <= i25) {
                        i4 = i3;
                        ac3VarQ0 = ac3VarQ1;
                        z = z2;
                        iAbs = i23;
                        i5 = i24;
                        break;
                    }
                    i22 = i3;
                }
                i21++;
                c2 = c2;
                i2 = 3;
            }
        }
        ac3 ac3VarJ2 = keh.J(ac3VarQ0, i5, i4);
        int i26 = ac3VarQ0.c / i4;
        ac3 ac3Var2 = new ac3();
        if (z) {
            ac3Var2.b(iAbs - 1, 2);
            ac3Var2.b(i26 - 1, 6);
            ac3VarJ = keh.J(ac3Var2, 28, 4);
        } else {
            ac3Var2.b(iAbs - 1, 5);
            ac3Var2.b(i26 - 1, 11);
            ac3VarJ = keh.J(ac3Var2, 40, 4);
        }
        int i27 = (z ? 11 : 14) + (iAbs << 2);
        int[] iArr3 = new int[i27];
        if (z) {
            for (int i28 = 0; i28 < i27; i28++) {
                iArr3[i28] = i28;
            }
            i6 = i27;
        } else {
            int i29 = i27 / 2;
            i6 = (((i29 - 1) / 15) * 2) + i27 + 1;
            int i30 = i6 / 2;
            for (int i31 = 0; i31 < i29; i31++) {
                int i32 = (i31 / 15) + i31;
                iArr3[(i29 - i31) - 1] = (i30 - i32) - 1;
                iArr3[i29 + i31] = i32 + i30 + 1;
            }
        }
        cc3 cc3Var = new cc3(i6, i6);
        int i33 = 0;
        for (int i34 = 0; i34 < iAbs; i34++) {
            int i35 = ((iAbs - i34) << 2) + (z ? 9 : 12);
            for (int i36 = 0; i36 < i35; i36++) {
                int i37 = i36 << 1;
                for (int i38 = 0; i38 < 2; i38++) {
                    if (ac3VarJ2.d(i33 + i37 + i38)) {
                        int i39 = i34 << 1;
                        cc3Var.b(iArr3[i39 + i38], iArr3[i39 + i36]);
                    }
                    if (ac3VarJ2.d((i35 << 1) + i33 + i37 + i38)) {
                        int i40 = i34 << 1;
                        cc3Var.b(iArr3[i40 + i36], iArr3[((i27 - 1) - i40) - i38]);
                    }
                    if (ac3VarJ2.d((i35 << 2) + i33 + i37 + i38)) {
                        int i41 = (i27 - 1) - (i34 << 1);
                        cc3Var.b(iArr3[i41 - i38], iArr3[i41 - i36]);
                    }
                    if (ac3VarJ2.d((i35 * 6) + i33 + i37 + i38)) {
                        int i42 = i34 << 1;
                        cc3Var.b(iArr3[((i27 - 1) - i42) - i36], iArr3[i42 + i38]);
                    }
                }
            }
            i33 += i35 << 3;
        }
        int i43 = i6 / 2;
        if (z) {
            for (int i44 = 0; i44 < 7; i44++) {
                int i45 = (i43 - 3) + i44;
                if (ac3VarJ.d(i44)) {
                    cc3Var.b(i45, i43 - 5);
                }
                if (ac3VarJ.d(i44 + 7)) {
                    cc3Var.b(i43 + 5, i45);
                }
                if (ac3VarJ.d(20 - i44)) {
                    cc3Var.b(i45, i43 + 5);
                }
                if (ac3VarJ.d(27 - i44)) {
                    cc3Var.b(i43 - 5, i45);
                }
            }
        } else {
            for (int i46 = 0; i46 < 10; i46++) {
                int i47 = (i46 / 5) + (i43 - 5) + i46;
                if (ac3VarJ.d(i46)) {
                    cc3Var.b(i47, i43 - 7);
                }
                if (ac3VarJ.d(i46 + 10)) {
                    cc3Var.b(i43 + 7, i47);
                }
                if (ac3VarJ.d(29 - i46)) {
                    cc3Var.b(i47, i43 + 7);
                }
                if (ac3VarJ.d(39 - i46)) {
                    cc3Var.b(i43 - 7, i47);
                }
            }
        }
        if (z) {
            keh.E(cc3Var, i43, 5);
        } else {
            keh.E(cc3Var, i43, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < (i27 / 2) - 1) {
                for (int i50 = i43 & 1; i50 < i6; i50 += 2) {
                    int i51 = i43 - i49;
                    cc3Var.b(i51, i50);
                    int i52 = i43 + i49;
                    cc3Var.b(i52, i50);
                    cc3Var.b(i50, i51);
                    cc3Var.b(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = cc3Var.b;
        int iMax = Math.max(200, i53);
        int i54 = cc3Var.c;
        int iMax2 = Math.max(200, i54);
        int iMin = Math.min(iMax / i53, iMax2 / i54);
        int i55 = (iMax - (i53 * iMin)) / 2;
        int i56 = (iMax2 - (i54 * iMin)) / 2;
        cc3 cc3Var2 = new cc3(iMax, iMax2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (cc3Var.a(i59, i57)) {
                    cc3Var2.c(i58, i56, iMin, iMin);
                }
                i59++;
                i58 += iMin;
            }
            i57++;
            i56 += iMin;
        }
        return cc3Var2;
    }

    public void l(xje xjeVar, u6d u6dVar, rk5 rk5Var, int i2) {
        tr4 tr4Var;
        mad madVar = u6dVar.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-955859074);
        int i3 = i2 | (wceVar.h(xjeVar) ? 4 : 2) | (wceVar.h(u6dVar) ? 32 : 16) | (wceVar.h(this) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (madVar.a instanceof fpy) {
                HashMap map = new HashMap();
                String key = p9d.ClusterCount.getKey();
                String key2 = p9d.TrailCount.getKey();
                key2.getClass();
                b5c[] b5cVarArr = {new b5c(key2)};
                y4c y4cVar = new y4c("get");
                y4cVar.a(b5cVarArr[0]);
                b5c[] b5cVarArr2 = {y4cVar.c()};
                y4c y4cVar2 = new y4c(Marker.ANY_NON_NULL_MARKER);
                y4cVar2.a(b5cVarArr2[0]);
                map.put(key, y4cVar2.c());
                tr4Var = new tr4(map);
            } else {
                tr4Var = null;
            }
            r6c.c(xjeVar, tr4Var, 30L, 12L, null);
            String str = u6dVar.a;
            ygk ygkVarB0 = f6j.b0(u6dVar.b);
            fjk fjkVarC0 = f6j.c0(madVar);
            String key3 = p9d.Cluster.getKey();
            key3.getClass();
            b5c[] b5cVarArr3 = {new b5c(key3)};
            y4c y4cVar3 = new y4c("has");
            y4cVar3.a(b5cVarArr3[0]);
            i(xjeVar, str, ygkVarB0, fjkVarC0, new lyc((Value) y4cVar3.c()), null, wceVar, (i3 & 14) | (ygk.i << 6) | (fjk.k << 9) | ((i3 << 12) & 3670016), 32);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) this, (Object) xjeVar, (Object) u6dVar, i2, (byte) 25);
        }
    }

    public void m(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1398897058);
        byte b2 = 2;
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            tfg tfgVarG = isg.G(new hv10(cn3.o0(2131232647, wceVar, 0), new bpy(R.string.profile_null_state_title_page_one), new bpy(R.string.activities_null_state_message_page_one)));
            zfx.b.getClass();
            float f2 = y29.G;
            cso csoVar = new cso(f2, f2, f2, 0.0f);
            float f3 = y29.E;
            gh5 gh5VarK = szr.K(-1714850754, wceVar, new zw(function0, b2));
            o7l o7lVar3 = l7l.b;
            j(tfgVarG, gh5VarK, f3, 0.0f, csoVar, o7lVar3, wceVar, 14180736);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ao3(this, function0, o7lVar2, i2, (byte) 0);
        }
    }

    public void n(Function0 function0, cpy cpyVar, o7l o7lVar, cpy cpyVar2, fu9 fu9Var, boolean z, hu9 hu9Var, boolean z2, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        boolean z3;
        hu9 hu9Var2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(488484582);
        int i3 = i2 | (wceVar.h(cpyVar) ? 256 : 128) | 3072 | (wceVar.h(cpyVar2) ? 16384 : 8192) | 114819072 | (wceVar.i(z2) ? 536870912 : 268435456);
        int i4 = (wceVar.h(this) ? 256 : 128) | 54;
        if (wceVar.t0(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            hu9 hu9Var3 = hu9.Auto;
            mx8 mx8Var = zfx.a;
            ufx ufxVar = py8.d;
            l29 l29Var = l29.d;
            int i5 = i3 << 6;
            int i6 = ((i3 >> 24) & SyslogConstants.LOG_ALERT) | 28038 | ((i4 << 9) & 458752);
            o7l o7lVar3 = l7l.b;
            g(function0, ufxVar, cpyVar, o7lVar3, cpyVar2, fu9Var, true, hu9Var3, z2, true, wceVar, (i5 & 3670016) | (57344 & i5) | 199686 | 918552576, i6, 0);
            o7lVar2 = o7lVar3;
            z3 = true;
            hu9Var2 = hu9Var3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z3 = z;
            hu9Var2 = hu9Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ud1(this, function0, cpyVar, o7lVar2, cpyVar2, fu9Var, z3, hu9Var2, z2, i2);
        }
    }

    public void o(ks ksVar, o7l o7lVar, rk5 rk5Var, int i2) {
        ksVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1084800133);
        int i3 = (wceVar.h(ksVar) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            scj.m(ksVar, ksVar.h().keySet(), wceVar, (i3 & 14) | 384);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) this, (Object) ksVar, (Object) o7lVar2, i2, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(final boolean z, final Function0 function0, final o7l o7lVar, final long j2, final jzk jzkVar, zyu zyuVar, fwq fwqVar, final gh5 gh5Var, rk5 rk5Var, final int i2) {
        final zyu zyuVar2;
        final fwq fwqVar2;
        zyu zyuVarL;
        int i3;
        fwq fwqVar3;
        zyu zyuVar3;
        fwq fwqVar4;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1143494031);
        int i4 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.g(j2) ? 2048 : 1024) | (wceVar.h(jzkVar) ? 16384 : 8192) | 1638400;
        boolean z2 = false;
        Object[] objArr = 0;
        if (wceVar.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                zyuVarL = szr.L(wceVar);
                i3 = i4 & (-458753);
                fwqVar3 = new fwq(14, objArr == true ? 1 : 0);
            } else {
                wceVar.w0();
                i3 = i4 & (-458753);
                zyuVarL = zyuVar;
                fwqVar3 = fwqVar;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new zhl(Boolean.FALSE);
                wceVar.R0(objO0);
            }
            zhl zhlVar = (zhl) objO0;
            zhlVar.q0(Boolean.valueOf(z));
            if (((Boolean) ((nqw) zhlVar.d).getValue()).booleanValue() || ((Boolean) ((nqw) zhlVar.e).getValue()).booleanValue()) {
                wceVar.F0(-1849239479);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = androidx.compose.runtime.b.d(new fo00(fo00.b), vlf.t);
                    wceVar.R0(objO1);
                }
                uhl uhlVar = (uhl) objO1;
                j39 j39Var = (j39) wceVar.n(lm5.h);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new g71(uhlVar, (byte) 4, z2);
                    wceVar.R0(objO2);
                }
                zyuVar3 = zyuVarL;
                fwqVar4 = fwqVar3;
                o81.a(new ulk(j2, jzkVar, j39Var, (Function2) objO2), function0, fwqVar4, szr.K(129069622, wceVar, new h71(zhlVar, uhlVar, zyuVar3, o7lVar, gh5Var, (byte) 1)), wceVar, (i3 & SyslogConstants.LOG_ALERT) | 3456, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1848245805);
                wceVar.w(false);
                zyuVar3 = zyuVarL;
                fwqVar4 = fwqVar3;
            }
            fwqVar2 = fwqVar4;
            zyuVar2 = zyuVar3;
        } else {
            wceVar.w0();
            zyuVar2 = zyuVar;
            fwqVar2 = fwqVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, function0, o7lVar, j2, jzkVar, zyuVar2, fwqVar2, gh5Var, i2) { // from class: rlk
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ o7l e;
                public final /* synthetic */ long f;
                public final /* synthetic */ jzk g;
                public final /* synthetic */ zyu h;
                public final /* synthetic */ fwq i;
                public final /* synthetic */ gh5 j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(113246209);
                    this.b.p(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.yx3
    public boolean p0(int i2, int i3) {
        return CamcorderProfile.hasProfile(i2, i3);
    }

    public void q(zhl zhlVar, uhl uhlVar, zyu zyuVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        uhl uhlVar2;
        Object objJ0;
        j210 j210VarO0;
        boolean z;
        boolean z2;
        Object objJ1;
        boolean z3;
        j210 j210VarO1;
        uhlVar.getClass();
        zyuVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-260820557);
        int i3 = i2 | (wceVar.h(zhlVar) ? 4 : 2) | (wceVar.h(zyuVar) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.j(gh5Var) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            pp00 pp00VarP = hzg.P(zhlVar, "DropDownMenu", wceVar, (i3 & 14) | 48);
            o210 o210Var = szr.e;
            boolean zI = pp00VarP.i();
            df1 df1Var = pp00VarP.a;
            pk5 pk5Var = qk5.a;
            if (zI) {
                wceVar.F0(1666827533);
                wceVar.w(false);
                objJ0 = df1Var.j0();
            } else {
                wceVar.F0(1666573488);
                boolean zH = wceVar.h(pp00VarP);
                objJ0 = wceVar.o0();
                if (zH || objJ0 == pk5Var) {
                    wpw wpwVarV = eo1.v();
                    Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
                    wpw wpwVarC = eo1.C(wpwVarV);
                    try {
                        Object objJ2 = df1Var.j0();
                        eo1.H(wpwVarV, wpwVarC, function1E);
                        wceVar.R0(objJ2);
                        objJ0 = objJ2;
                    } catch (Throwable th) {
                        eo1.H(wpwVarV, wpwVarC, function1E);
                        throw th;
                    }
                }
                wceVar.w(false);
            }
            boolean zBooleanValue = ((Boolean) objJ0).booleanValue();
            wceVar.F0(-27519281);
            float f2 = zBooleanValue ? 1.0f : 0.8f;
            wceVar.w(false);
            Float fValueOf = Float.valueOf(f2);
            boolean zH2 = wceVar.h(pp00VarP);
            Object objO0 = wceVar.o0();
            byte b2 = 6;
            if (zH2 || objO0 == pk5Var) {
                objO0 = pqw.b(new iz6(pp00VarP, b2));
                wceVar.R0(objO0);
            }
            boolean zBooleanValue2 = ((Boolean) ((w5x) objO0).getValue()).booleanValue();
            wceVar.F0(-27519281);
            float f3 = zBooleanValue2 ? 1.0f : 0.8f;
            wceVar.w(false);
            Float fValueOf2 = Float.valueOf(f3);
            boolean zH3 = wceVar.h(pp00VarP);
            Object objO1 = wceVar.o0();
            if (zH3 || objO1 == pk5Var) {
                objO1 = pqw.b(new iz6(pp00VarP, (byte) 7));
                wceVar.R0(objO1);
            }
            gp00 gp00Var = (gp00) ((w5x) objO1).getValue();
            gp00Var.getClass();
            wceVar.F0(257850794);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (gp00Var.c(bool, bool2)) {
                j210VarO0 = uq50.o0(SyslogConstants.LOG_CLOCK, 0, wx9.b, 2);
                z = false;
            } else {
                j210VarO0 = uq50.o0(1, 74, null, 4);
                z = false;
            }
            wceVar.w(z);
            ip00 ip00VarR = hzg.r(pp00VarP, fValueOf, fValueOf2, j210VarO0, o210Var, wceVar, 0);
            if (pp00VarP.i()) {
                z2 = false;
                wceVar.F0(1666827533);
                wceVar.w(false);
                objJ1 = df1Var.j0();
            } else {
                wceVar.F0(1666573488);
                boolean zH4 = wceVar.h(pp00VarP);
                objJ1 = wceVar.o0();
                if (zH4 || objJ1 == pk5Var) {
                    wpw wpwVarV2 = eo1.v();
                    Function1 function1E2 = wpwVarV2 != null ? wpwVarV2.e() : null;
                    wpw wpwVarC2 = eo1.C(wpwVarV2);
                    try {
                        Object objJ3 = df1Var.j0();
                        eo1.H(wpwVarV2, wpwVarC2, function1E2);
                        wceVar.R0(objJ3);
                        objJ1 = objJ3;
                    } catch (Throwable th2) {
                        eo1.H(wpwVarV2, wpwVarC2, function1E2);
                        throw th2;
                    }
                }
                wceVar.w(false);
                z2 = false;
            }
            boolean zBooleanValue3 = ((Boolean) objJ1).booleanValue();
            wceVar.F0(-1794764573);
            float f4 = zBooleanValue3 ? 1.0f : 0.0f;
            wceVar.w(z2);
            Float fValueOf3 = Float.valueOf(f4);
            boolean zH5 = wceVar.h(pp00VarP);
            Object objO2 = wceVar.o0();
            if (zH5 || objO2 == pk5Var) {
                objO2 = pqw.b(new iz6(pp00VarP, (byte) 8));
                wceVar.R0(objO2);
            }
            boolean zBooleanValue4 = ((Boolean) ((w5x) objO2).getValue()).booleanValue();
            wceVar.F0(-1794764573);
            float f5 = zBooleanValue4 ? 1.0f : 0.0f;
            wceVar.w(false);
            Float fValueOf4 = Float.valueOf(f5);
            boolean zH6 = wceVar.h(pp00VarP);
            Object objO3 = wceVar.o0();
            if (zH6 || objO3 == pk5Var) {
                objO3 = pqw.b(new iz6(pp00VarP, (byte) 9));
                wceVar.R0(objO3);
            }
            gp00 gp00Var2 = (gp00) ((w5x) objO3).getValue();
            gp00Var2.getClass();
            wceVar.F0(-1509394498);
            if (gp00Var2.c(bool, bool2)) {
                z3 = false;
                j210VarO1 = uq50.o0(30, 0, null, 6);
            } else {
                z3 = false;
                j210VarO1 = uq50.o0(75, 0, null, 6);
            }
            j210 j210Var = j210VarO1;
            wceVar.w(z3);
            ip00 ip00VarR2 = hzg.r(pp00VarP, fValueOf3, fValueOf4, j210Var, o210Var, wceVar, 0);
            boolean zH7 = wceVar.h(ip00VarR) | wceVar.h(ip00VarR2);
            Object objO4 = wceVar.o0();
            if (zH7 || objO4 == pk5Var) {
                uhlVar2 = uhlVar;
                objO4 = new slk(uhlVar2, ip00VarR, ip00VarR2, (byte) 0);
                wceVar.R0(objO4);
            } else {
                uhlVar2 = uhlVar;
            }
            o7l o7lVarZ = ln1.Z(l7l.b, (Function1) objO4);
            owt owtVar = nk6.b;
            mx8 mx8Var = zfx.a;
            eo1.b(o7lVarZ, owtVar, py8.d.d(wceVar), 0L, new ug3(1.0f, new wrw(hz8.d.d(wceVar))), 8.0f, szr.K(-868107856, wceVar, new tlk(o7lVar, zyuVar, gh5Var, (byte) 0)), wceVar, 1572864, 8);
            wceVar = wceVar;
        } else {
            uhlVar2 = uhlVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(this, zhlVar, uhlVar2, zyuVar, o7lVar, gh5Var, i2, HttpConstants.CR);
        }
    }

    public void r(Function0 function0, bpy bpyVar, o7l o7lVar, cpy cpyVar, fu9 fu9Var, boolean z, hu9 hu9Var, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        boolean z2;
        hu9 hu9Var2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-774321704);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(bpyVar) ? 256 : 128) | 3072 | (wceVar.h(cpyVar) ? 16384 : 8192) | 102236160;
        int i4 = 54 | (wceVar.h(this) ? 256 : 128);
        if (wceVar.t0(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            hu9 hu9Var3 = hu9.Auto;
            mx8 mx8Var = zfx.a;
            ufx ufxVar = py8.d;
            l29 l29Var = l29.d;
            int i5 = i3 & 14;
            int i6 = i3 << 6;
            o7l o7lVar3 = l7l.b;
            g(function0, ufxVar, bpyVar, o7lVar3, cpyVar, fu9Var, true, hu9Var3, false, false, wceVar, (i6 & 3670016) | i5 | 3072 | (57344 & i6) | 196608 | 918552576, 28086 | ((i4 << 9) & 458752), 0);
            o7lVar2 = o7lVar3;
            hu9Var2 = hu9Var3;
            z2 = true;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z2 = z;
            hu9Var2 = hu9Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(this, function0, bpyVar, o7lVar2, cpyVar, fu9Var, z2, hu9Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x0150  */
    /* JADX WARN: Code duplicated, block: B:106:0x016e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    public void s(xje xjeVar, String str, b5c b5cVar, s7g s7gVar, boolean z, boolean z2, b5c b5cVar2, Function1 function1, rk5 rk5Var, int i2, int i3) {
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        b5c b5cVar3;
        int i8;
        int i9;
        Function1 function2;
        int i10;
        int i11;
        byte b2;
        boolean z5;
        Function1 function3;
        boolean z6;
        b5c b5cVar4;
        f6s f6sVarE;
        pk5 pk5Var;
        Object objD;
        cyx cyxVar;
        Object objO0;
        xjeVar.getClass();
        str.getClass();
        b5cVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-365070171);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(xjeVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(b5cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.f(s7gVar == null ? -1 : s7gVar.ordinal()) ? 2048 : 1024;
        }
        int i12 = i3 & 16;
        if (i12 == 0) {
            if ((i2 & 24576) == 0) {
                z3 = z;
                i4 |= wceVar.i(z3) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (wceVar.i(z4)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    if ((1572864 & i2) == 0) {
                        b5cVar3 = b5cVar2;
                        if (wceVar.j(b5cVar3)) {
                            i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 128;
                    if (i9 != 0) {
                        if ((12582912 & i2) == 0) {
                            function2 = function1;
                            if (wceVar.j(function2)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i4 |= i10;
                        }
                        i11 = i4;
                        b2 = 0;
                        if ((4793491 & i4) != 4793490) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (wceVar.t0(i11 & 1, z5)) {
                            if (i12 != 0) {
                                z3 = false;
                            }
                            if (i5 != 0) {
                                z4 = false;
                            }
                            if (i7 != 0) {
                                b5cVar3 = null;
                            }
                            pk5Var = qk5.a;
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new byx(b2);
                                    wceVar.R0(objO0);
                                }
                                function3 = (Function1) objO0;
                            } else {
                                function3 = function2;
                            }
                            objD = d6e.d(830656548, -492369756, wceVar);
                            if (objD == pk5Var) {
                                objD = new cyx();
                                wceVar.R0(objD);
                            }
                            wceVar.w(false);
                            cyxVar = (cyx) objD;
                            ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                            cyxVar.b(f6j.a0(s7gVar));
                            ((nqw) cyxVar.b).setValue(new lg3(z3));
                            ((nqw) cyxVar.d).setValue(new lg3(z4));
                            if (b5cVar3 != null) {
                                ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                            }
                            function3.invoke(cyxVar);
                            Unit unit = Unit.a;
                            e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                            wceVar.w(false);
                        } else {
                            wceVar.w0();
                            function3 = function2;
                        }
                        z6 = z4;
                        b5cVar4 = b5cVar3;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                        }
                    }
                    i4 |= 12582912;
                    function2 = function1;
                    i11 = i4;
                    b2 = 0;
                    if ((4793491 & i4) != 4793490) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i11 & 1, z5)) {
                        if (i12 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        if (i7 != 0) {
                            b5cVar3 = null;
                        }
                        pk5Var = qk5.a;
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new byx(b2);
                                wceVar.R0(objO0);
                            }
                            function3 = (Function1) objO0;
                        } else {
                            function3 = function2;
                        }
                        objD = d6e.d(830656548, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new cyx();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        cyxVar = (cyx) objD;
                        ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                        cyxVar.b(f6j.a0(s7gVar));
                        ((nqw) cyxVar.b).setValue(new lg3(z3));
                        ((nqw) cyxVar.d).setValue(new lg3(z4));
                        if (b5cVar3 != null) {
                            ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                        }
                        function3.invoke(cyxVar);
                        Unit unit2 = Unit.a;
                        e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                        wceVar.w(false);
                    } else {
                        wceVar.w0();
                        function3 = function2;
                    }
                    z6 = z4;
                    b5cVar4 = b5cVar3;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                    }
                }
                i4 |= 1572864;
                b5cVar3 = b5cVar2;
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((12582912 & i2) == 0) {
                        function2 = function1;
                        if (wceVar.j(function2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    b2 = 0;
                    if ((4793491 & i4) != 4793490) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i11 & 1, z5)) {
                        if (i12 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        if (i7 != 0) {
                            b5cVar3 = null;
                        }
                        pk5Var = qk5.a;
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new byx(b2);
                                wceVar.R0(objO0);
                            }
                            function3 = (Function1) objO0;
                        } else {
                            function3 = function2;
                        }
                        objD = d6e.d(830656548, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new cyx();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        cyxVar = (cyx) objD;
                        ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                        cyxVar.b(f6j.a0(s7gVar));
                        ((nqw) cyxVar.b).setValue(new lg3(z3));
                        ((nqw) cyxVar.d).setValue(new lg3(z4));
                        if (b5cVar3 != null) {
                            ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                        }
                        function3.invoke(cyxVar);
                        Unit unit3 = Unit.a;
                        e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                        wceVar.w(false);
                    } else {
                        wceVar.w0();
                        function3 = function2;
                    }
                    z6 = z4;
                    b5cVar4 = b5cVar3;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                    }
                }
                i4 |= 12582912;
                function2 = function1;
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit4 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 196608;
            z4 = z2;
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    b5cVar3 = b5cVar2;
                    if (wceVar.j(b5cVar3)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((12582912 & i2) == 0) {
                        function2 = function1;
                        if (wceVar.j(function2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    b2 = 0;
                    if ((4793491 & i4) != 4793490) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i11 & 1, z5)) {
                        if (i12 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        if (i7 != 0) {
                            b5cVar3 = null;
                        }
                        pk5Var = qk5.a;
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new byx(b2);
                                wceVar.R0(objO0);
                            }
                            function3 = (Function1) objO0;
                        } else {
                            function3 = function2;
                        }
                        objD = d6e.d(830656548, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new cyx();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        cyxVar = (cyx) objD;
                        ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                        cyxVar.b(f6j.a0(s7gVar));
                        ((nqw) cyxVar.b).setValue(new lg3(z3));
                        ((nqw) cyxVar.d).setValue(new lg3(z4));
                        if (b5cVar3 != null) {
                            ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                        }
                        function3.invoke(cyxVar);
                        Unit unit5 = Unit.a;
                        e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                        wceVar.w(false);
                    } else {
                        wceVar.w0();
                        function3 = function2;
                    }
                    z6 = z4;
                    b5cVar4 = b5cVar3;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                    }
                }
                i4 |= 12582912;
                function2 = function1;
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit6 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 1572864;
            b5cVar3 = b5cVar2;
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((12582912 & i2) == 0) {
                    function2 = function1;
                    if (wceVar.j(function2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit7 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 12582912;
            function2 = function1;
            i11 = i4;
            b2 = 0;
            if ((4793491 & i4) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i11 & 1, z5)) {
                if (i12 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    b5cVar3 = null;
                }
                pk5Var = qk5.a;
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new byx(b2);
                        wceVar.R0(objO0);
                    }
                    function3 = (Function1) objO0;
                } else {
                    function3 = function2;
                }
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyxVar = (cyx) objD;
                ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                cyxVar.b(f6j.a0(s7gVar));
                ((nqw) cyxVar.b).setValue(new lg3(z3));
                ((nqw) cyxVar.d).setValue(new lg3(z4));
                if (b5cVar3 != null) {
                    ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                }
                function3.invoke(cyxVar);
                Unit unit8 = Unit.a;
                e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else {
                wceVar.w0();
                function3 = function2;
            }
            z6 = z4;
            b5cVar4 = b5cVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
            }
        }
        i4 |= 24576;
        z3 = z;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z2;
                if (wceVar.i(z4)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    b5cVar3 = b5cVar2;
                    if (wceVar.j(b5cVar3)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((12582912 & i2) == 0) {
                        function2 = function1;
                        if (wceVar.j(function2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    b2 = 0;
                    if ((4793491 & i4) != 4793490) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i11 & 1, z5)) {
                        if (i12 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        if (i7 != 0) {
                            b5cVar3 = null;
                        }
                        pk5Var = qk5.a;
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new byx(b2);
                                wceVar.R0(objO0);
                            }
                            function3 = (Function1) objO0;
                        } else {
                            function3 = function2;
                        }
                        objD = d6e.d(830656548, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new cyx();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        cyxVar = (cyx) objD;
                        ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                        cyxVar.b(f6j.a0(s7gVar));
                        ((nqw) cyxVar.b).setValue(new lg3(z3));
                        ((nqw) cyxVar.d).setValue(new lg3(z4));
                        if (b5cVar3 != null) {
                            ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                        }
                        function3.invoke(cyxVar);
                        Unit unit9 = Unit.a;
                        e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                        wceVar.w(false);
                    } else {
                        wceVar.w0();
                        function3 = function2;
                    }
                    z6 = z4;
                    b5cVar4 = b5cVar3;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                    }
                }
                i4 |= 12582912;
                function2 = function1;
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit10 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 1572864;
            b5cVar3 = b5cVar2;
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((12582912 & i2) == 0) {
                    function2 = function1;
                    if (wceVar.j(function2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit11 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 12582912;
            function2 = function1;
            i11 = i4;
            b2 = 0;
            if ((4793491 & i4) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i11 & 1, z5)) {
                if (i12 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    b5cVar3 = null;
                }
                pk5Var = qk5.a;
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new byx(b2);
                        wceVar.R0(objO0);
                    }
                    function3 = (Function1) objO0;
                } else {
                    function3 = function2;
                }
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyxVar = (cyx) objD;
                ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                cyxVar.b(f6j.a0(s7gVar));
                ((nqw) cyxVar.b).setValue(new lg3(z3));
                ((nqw) cyxVar.d).setValue(new lg3(z4));
                if (b5cVar3 != null) {
                    ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                }
                function3.invoke(cyxVar);
                Unit unit12 = Unit.a;
                e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else {
                wceVar.w0();
                function3 = function2;
            }
            z6 = z4;
            b5cVar4 = b5cVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
            }
        }
        i4 |= 196608;
        z4 = z2;
        i7 = i3 & 64;
        if (i7 != 0) {
            if ((1572864 & i2) == 0) {
                b5cVar3 = b5cVar2;
                if (wceVar.j(b5cVar3)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((12582912 & i2) == 0) {
                    function2 = function1;
                    if (wceVar.j(function2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                b2 = 0;
                if ((4793491 & i4) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i11 & 1, z5)) {
                    if (i12 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        b5cVar3 = null;
                    }
                    pk5Var = qk5.a;
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new byx(b2);
                            wceVar.R0(objO0);
                        }
                        function3 = (Function1) objO0;
                    } else {
                        function3 = function2;
                    }
                    objD = d6e.d(830656548, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new cyx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    cyxVar = (cyx) objD;
                    ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                    cyxVar.b(f6j.a0(s7gVar));
                    ((nqw) cyxVar.b).setValue(new lg3(z3));
                    ((nqw) cyxVar.d).setValue(new lg3(z4));
                    if (b5cVar3 != null) {
                        ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                    }
                    function3.invoke(cyxVar);
                    Unit unit13 = Unit.a;
                    e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                    function3 = function2;
                }
                z6 = z4;
                b5cVar4 = b5cVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
                }
            }
            i4 |= 12582912;
            function2 = function1;
            i11 = i4;
            b2 = 0;
            if ((4793491 & i4) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i11 & 1, z5)) {
                if (i12 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    b5cVar3 = null;
                }
                pk5Var = qk5.a;
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new byx(b2);
                        wceVar.R0(objO0);
                    }
                    function3 = (Function1) objO0;
                } else {
                    function3 = function2;
                }
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyxVar = (cyx) objD;
                ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                cyxVar.b(f6j.a0(s7gVar));
                ((nqw) cyxVar.b).setValue(new lg3(z3));
                ((nqw) cyxVar.d).setValue(new lg3(z4));
                if (b5cVar3 != null) {
                    ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                }
                function3.invoke(cyxVar);
                Unit unit14 = Unit.a;
                e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else {
                wceVar.w0();
                function3 = function2;
            }
            z6 = z4;
            b5cVar4 = b5cVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
            }
        }
        i4 |= 1572864;
        b5cVar3 = b5cVar2;
        i9 = i3 & 128;
        if (i9 != 0) {
            if ((12582912 & i2) == 0) {
                function2 = function1;
                if (wceVar.j(function2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            i11 = i4;
            b2 = 0;
            if ((4793491 & i4) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i11 & 1, z5)) {
                if (i12 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    b5cVar3 = null;
                }
                pk5Var = qk5.a;
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new byx(b2);
                        wceVar.R0(objO0);
                    }
                    function3 = (Function1) objO0;
                } else {
                    function3 = function2;
                }
                objD = d6e.d(830656548, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new cyx();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                cyxVar = (cyx) objD;
                ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
                cyxVar.b(f6j.a0(s7gVar));
                ((nqw) cyxVar.b).setValue(new lg3(z3));
                ((nqw) cyxVar.d).setValue(new lg3(z4));
                if (b5cVar3 != null) {
                    ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
                }
                function3.invoke(cyxVar);
                Unit unit15 = Unit.a;
                e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else {
                wceVar.w0();
                function3 = function2;
            }
            z6 = z4;
            b5cVar4 = b5cVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
            }
        }
        i4 |= 12582912;
        function2 = function1;
        i11 = i4;
        b2 = 0;
        if ((4793491 & i4) != 4793490) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i11 & 1, z5)) {
            if (i12 != 0) {
                z3 = false;
            }
            if (i5 != 0) {
                z4 = false;
            }
            if (i7 != 0) {
                b5cVar3 = null;
            }
            pk5Var = qk5.a;
            if (i9 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new byx(b2);
                    wceVar.R0(objO0);
                }
                function3 = (Function1) objO0;
            } else {
                function3 = function2;
            }
            objD = d6e.d(830656548, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new cyx();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            cyxVar = (cyx) objD;
            ((nqw) cyxVar.e).setValue(new peg(b5cVar, null));
            cyxVar.b(f6j.a0(s7gVar));
            ((nqw) cyxVar.b).setValue(new lg3(z3));
            ((nqw) cyxVar.d).setValue(new lg3(z4));
            if (b5cVar3 != null) {
                ((nqw) cyxVar.t).setValue(new rl9((Value) b5cVar3));
            }
            function3.invoke(cyxVar);
            Unit unit16 = Unit.a;
            e9j.z(xjeVar, str, cyxVar, wceVar, (i11 & SyslogConstants.LOG_ALERT) | 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
            function3 = function2;
        }
        z6 = z4;
        b5cVar4 = b5cVar3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jqf(this, xjeVar, str, b5cVar, s7gVar, z3, z6, b5cVar4, function3, i2, i3);
        }
    }

    public void t(xje xjeVar, String str, x6d x6dVar, Set set, Function1 function1, rk5 rk5Var, int i2) {
        Set set2;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1298562330);
        int i3 = i2 | (wceVar.h(xjeVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(x6dVar) ? 256 : 128) | 3072 | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.h(this) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            set2 = jaa.b;
            ygk ygkVarB0 = f6j.b0(x6dVar);
            lyc lycVarD = f9j.D(set2);
            int i4 = (i3 & 14) | 3072 | (i3 & SyslogConstants.LOG_ALERT) | (ygk.i << 6);
            int i5 = i3 << 3;
            i(xjeVar, str, ygkVarB0, null, lycVarD, function1, wceVar, i4 | (458752 & i5) | (i5 & 3670016), 0);
        } else {
            wceVar.w0();
            set2 = set;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new row(this, xjeVar, str, x6dVar, set2, function1, i2, (byte) 3);
        }
    }

    public void u(xje xjeVar, String str, b5c b5cVar, mad madVar, s7g s7gVar, b5c b5cVar2, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar;
        str.getClass();
        b5cVar.getClass();
        madVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1869625655);
        int i3 = i2 | (wceVar2.h(xjeVar) ? 4 : 2) | (wceVar2.j(b5cVar) ? 256 : 128) | (wceVar2.h(madVar) ? 2048 : 1024) | 1769472 | (wceVar2.j(b5cVar2) ? 8388608 : 4194304) | (wceVar2.j(function1) ? 67108864 : 33554432) | (wceVar2.h(this) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            fjk fjkVarC0 = f6j.c0(madVar);
            boolean zJ = wceVar2.j(fjkVarC0) | ((i3 & 234881024) == 67108864);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new mdw((Object) fjkVarC0, (Object) function1, (byte) 15);
                wceVar2.R0(objO0);
            }
            int i4 = i3 & 1022;
            int i5 = i3 >> 3;
            wceVar = wceVar2;
            s(xjeVar, str, b5cVar, s7gVar, false, false, b5cVar2, (Function1) objO0, wceVar, i4 | 224256 | (3670016 & i5) | (i5 & 234881024), 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(this, xjeVar, str, b5cVar, madVar, s7gVar, b5cVar2, function1, i2, (byte) 10);
        }
    }

    @Override // defpackage.ex7
    public Iterable v(Object obj) {
        dgh[] dghVarArr = qbh.i;
        return ((fw3) obj).q0().i();
    }

    public void w(xje xjeVar, String str, x6d x6dVar, mad madVar, Set set, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(220317520);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(xjeVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(x6dVar) : wceVar2.j(x6dVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar2.h(madVar) : wceVar2.j(madVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? wceVar2.h(set) : wceVar2.j(set) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.h(this) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            wceVar = wceVar2;
            i(xjeVar, str, f6j.b0(x6dVar), f6j.c0(madVar), f9j.D(set), function1, wceVar, (i3 & 126) | (ygk.i << 6) | (fjk.k << 9) | (458752 & i3) | (i3 & 3670016), 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3(this, xjeVar, str, x6dVar, madVar, set, function1, i2, HttpConstants.CR);
        }
    }

    public void x(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-707472623);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            tfg tfgVarH = isg.H(new hv10(cn3.o0(2131232647, wceVar, 0), new bpy(R.string.profile_null_state_title_page_one), new bpy(R.string.profile_null_state_message_page_one)), new hv10(cn3.o0(2131232648, wceVar, 0), new bpy(R.string.profile_null_state_title_page_two), new bpy(R.string.profile_null_state_message_page_two)));
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.H;
            j(tfgVarH, szr.K(-1467117327, wceVar, new zw(function0, (byte) 3)), f3, f3, new cso(f2, f2, f2, f3), o7lVar, wceVar, ((i3 << 15) & 3670016) | 12583296);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ao3(this, function0, o7lVar, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public void y(int i2, int i3, rk5 rk5Var, o7l o7lVar, ufx ufxVar) {
        o7l o7lVar2;
        int i4;
        ufx ufxVar2;
        int i5;
        ufx ufxVar3;
        int i6;
        boolean z;
        o7l o7lVar3;
        bbt bbtVar;
        bbt bbtVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        bbt bbtVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(691624523);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2 | (wceVar.h(o7lVar2) ? 4 : 2);
        }
        if ((i3 & 2) == 0) {
            ufx ufxVar4 = ufxVar;
            boolean zH = wceVar.h(ufxVar4);
            ufxVar2 = ufxVar4;
            if (zH) {
                i5 = 32;
                ufxVar3 = ufxVar4;
            }
            i6 = i4 | i5;
            if ((i6 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if (i7 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    bbtVar3 = ufxVar3;
                    if ((i3 & 2) != 0) {
                        mx8 mx8Var = zfx.a;
                        i6 &= -113;
                        bbtVar3 = w19.d;
                    }
                } else {
                    wceVar.w0();
                    if ((i3 & 2) != 0) {
                        i6 &= -113;
                    }
                    o7lVar4 = o7lVar2;
                    bbtVar3 = ufxVar3;
                }
                wceVar.x();
                rj3.a(yg8.n(phw.d(o7lVar4, 1.0f), bbtVar3.a(wceVar, (i6 >> 3) & 14).a, bb20.k), wceVar, 0);
                o7lVar3 = o7lVar4;
                bbtVar = bbtVar3;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                bbtVar = ufxVar3;
            }
            bbtVar2 = bbtVar;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new xq((byte) 0, i2, i3, (Object) this, (Object) o7lVar3, (Object) bbtVar2);
            }
        }
        ufxVar2 = ufxVar;
        i5 = 16;
        ufxVar3 = ufxVar2;
        i6 = i4 | i5;
        if ((i6 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                bbtVar3 = ufxVar3;
                if ((i3 & 2) != 0) {
                    mx8 mx8Var2 = zfx.a;
                    i6 &= -113;
                    bbtVar3 = w19.d;
                }
            } else {
                if (i7 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                bbtVar3 = ufxVar3;
                if ((i3 & 2) != 0) {
                    mx8 mx8Var3 = zfx.a;
                    i6 &= -113;
                    bbtVar3 = w19.d;
                }
            }
            wceVar.x();
            rj3.a(yg8.n(phw.d(o7lVar4, 1.0f), bbtVar3.a(wceVar, (i6 >> 3) & 14).a, bb20.k), wceVar, 0);
            o7lVar3 = o7lVar4;
            bbtVar = bbtVar3;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            bbtVar = ufxVar3;
        }
        bbtVar2 = bbtVar;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((byte) 0, i2, i3, (Object) this, (Object) o7lVar3, (Object) bbtVar2);
        }
    }

    @Override // defpackage.m9i
    public void e() {
    }
}
