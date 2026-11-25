package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Location;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ColorTheme;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q93 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public /* synthetic */ boolean k;
    public Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(ilq ilqVar, boolean z, rmq rmqVar, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 17;
        this.l = ilqVar;
        this.i = z;
        this.j = rmqVar;
        this.k = z2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0337  */
    /* JADX WARN: Code duplicated, block: B:104:0x0388  */
    /* JADX WARN: Code duplicated, block: B:107:0x0394  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ac A[LOOP:4: B:109:0x03a6->B:111:0x03ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:120:0x040e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0413  */
    /* JADX WARN: Code duplicated, block: B:124:0x0419  */
    /* JADX WARN: Code duplicated, block: B:125:0x041c  */
    /* JADX WARN: Code duplicated, block: B:143:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:147:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:148:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:150:0x0503  */
    /* JADX WARN: Code duplicated, block: B:151:0x0506  */
    /* JADX WARN: Code duplicated, block: B:154:0x0546  */
    /* JADX WARN: Code duplicated, block: B:157:0x054e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0551  */
    /* JADX WARN: Code duplicated, block: B:161:0x0563  */
    /* JADX WARN: Code duplicated, block: B:162:0x056f  */
    /* JADX WARN: Code duplicated, block: B:165:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:168:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:173:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ad A[PHI: r2
  0x00ad: PHI (r2v117 java.lang.Object) = (r2v116 java.lang.Object), (r2v139 java.lang.Object) binds: [B:16:0x008c, B:24:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:421:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:424:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:425:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:428:0x0b9f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:429:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:430:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:432:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:434:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:435:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:438:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:441:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:444:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:445:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:450:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:47:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x0167  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175 A[LOOP:5: B:49:0x016f->B:51:0x0175, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01be  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0207  */
    /* JADX WARN: Code duplicated, block: B:65:0x0217  */
    /* JADX WARN: Code duplicated, block: B:68:0x0225  */
    /* JADX WARN: Code duplicated, block: B:71:0x0243  */
    /* JADX WARN: Code duplicated, block: B:74:0x025e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0261  */
    /* JADX WARN: Code duplicated, block: B:78:0x026f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0296  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:97:0x0304 A[LOOP:3: B:95:0x02fe->B:97:0x0304, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0175, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0304, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r24v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v9 */
    /* JADX WARN: Type inference failed for: r2v136 */
    /* JADX WARN: Type inference failed for: r2v137, types: [nfx] */
    /* JADX WARN: Type inference failed for: r2v142 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r37v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v138 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v35 */
    private final Object b(Object obj) throws Throwable {
        Object objK0;
        dbu dbuVar;
        Throwable th;
        ArrayList arrayList;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String strValueOf;
        ?? r28;
        String str2;
        vei veiVarB;
        ?? A;
        j89 j89Var;
        String strJ;
        l9a l9aVar;
        String str3;
        l9a l9aVar2;
        Instant instant;
        String str4;
        ?? label;
        ArrayList arrayList2;
        String strH;
        Object obj2;
        vei veiVarB2;
        String strA;
        j89 j89Var2;
        String strF;
        l9a l9aVar3;
        String strB0;
        l9a l9aVar4;
        cty ctyVar;
        List listJ;
        h8x h8xVar;
        ?? r24;
        ?? r26;
        String str5;
        vei veiVarB3;
        vei veiVarB4;
        Iterator it;
        vei veiVarB5;
        Long l;
        ArrayList arrayList3;
        Instant instant2;
        String str6;
        String str7;
        String str8;
        vei veiVarB6;
        String str9;
        Integer num;
        int i9;
        int i10;
        Iterator it2;
        String str10;
        String str11;
        h8x h8xVar2;
        String str12;
        StringBuilder sb;
        String str13;
        Iterator it3;
        wdk wdkVar = (wdk) this.j;
        e6x e6xVar = wdkVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        Throwable th2 = null;
        if (!z) {
            hzg.W(obj);
            e6xVar.m(null, mex.d);
            dbu dbuVar2 = wdkVar.h;
            ov9 ov9Var = wdkVar.g;
            this.l = dbuVar2;
            this.i = true;
            objK0 = ov9Var.k0(this);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            dbuVar = dbuVar2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dbuVar = (dbu) this.l;
            hzg.W(obj);
            objK0 = obj;
        }
        kex kexVar = (kex) objK0;
        dbuVar.getClass();
        kexVar.getClass();
        ArrayList arrayList4 = kexVar.b;
        ArrayList arrayList5 = kexVar.d;
        ArrayList arrayList6 = kexVar.e;
        ArrayList arrayList7 = kexVar.c;
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it4 = arrayList4.iterator();
        while (true) {
            th = th2;
            arrayList = arrayList4;
            if (!it4.hasNext()) {
                break;
            }
            rex rexVar = (rex) it4.next();
            rexVar.getClass();
            Iterator it5 = it4;
            bpp bppVar = rexVar.h;
            wdk wdkVar2 = wdkVar;
            List list = rexVar.j;
            String str14 = rexVar.b;
            String str15 = rexVar.i;
            e6x e6xVar2 = e6xVar;
            Object objB = bppVar.c;
            if (objB != null) {
                r24 = objB;
            } else {
                tex texVar = (tex) CollectionsKt.firstOrNull(rexVar.b());
                ?? r2 = texVar != null ? texVar.b : th;
                objB = r2 != 0 ? r2.b() : th;
                if (objB == null) {
                    r24 = str14;
                } else {
                    r24 = objB;
                }
            }
            String str16 = rexVar.b;
            vei veiVarB7 = a.b();
            ArrayList arrayList9 = arrayList5;
            String str17 = bppVar.c;
            if (str17 != null) {
                veiVarB7.add(str17);
            }
            Iterator it6 = rexVar.b().iterator();
            while (it6.hasNext()) {
                Iterator it7 = it6;
                tex texVar2 = (tex) it6.next();
                ArrayList arrayList10 = arrayList6;
                kex kexVar2 = kexVar;
                ArrayList arrayList11 = arrayList7;
                veiVarB7.add(texVar2.b.b() + " (" + texVar2.a.getLabel() + ")");
                String strA2 = texVar2.b.a();
                if (strA2 != null) {
                    veiVarB7.add(strA2);
                }
                it6 = it7;
                arrayList6 = arrayList10;
                kexVar = kexVar2;
                arrayList7 = arrayList11;
            }
            kex kexVar3 = kexVar;
            ArrayList arrayList12 = arrayList6;
            ArrayList arrayList13 = arrayList7;
            veiVarB7.add(str14);
            tfg tfgVarC0 = isg.c0(a.a(veiVarB7));
            if (str15 != null) {
                str5 = "UNPARSED";
            } else {
                if (rexVar.a()) {
                    str5 = "ID MISMATCH";
                } else {
                    r26 = th;
                }
                veiVarB3 = a.b();
                veiVarB3.add(new j89(HttpHeaders.Names.ORIGIN, rexVar.a.getLabel()));
                veiVarB4 = a.b();
                if (rexVar.b().isEmpty()) {
                    veiVarB4.add(new j89("Style id", "not declared, and the file name does not encode one", l9a.Caution));
                } else {
                    it = rexVar.b().iterator();
                    while (it.hasNext()) {
                        tex texVar3 = (tex) it.next();
                        y9g y9gVar = texVar3.a;
                        nfx nfxVar = texVar3.b;
                        Iterator it8 = it;
                        veiVarB4.add(new j89(rr4.l("Id ", y9gVar.getLabel()), nfxVar.b()));
                        veiVarB4.add(qej.U("Studio (" + texVar3.a.getLabel() + ")", nfxVar));
                        it = it8;
                    }
                    if (rexVar.a()) {
                        veiVarB4.add(new j89("Why they differ", "Expected on a non-production flavor. CopyMapboxStyleToCache writes the bundled alltrails.json asset into the cache under this flavor's style id, so the file name says one style while the contents say the production one. It stops disagreeing once loadVectorStyle fetches the real style over the network.", l9a.Caution));
                    }
                }
                veiVarB3.addAll(a.a(veiVarB4));
                veiVarB3.add(new j89(CookieHeaderNames.PATH, rexVar.c));
                veiVarB5 = a.b();
                l = rexVar.d;
                arrayList3 = rexVar.g;
                if (l != null) {
                    veiVarB5.add(new j89("Size", jdk.d(l.longValue())));
                }
                instant2 = rexVar.e;
                if (instant2 != null || (str6 = jdk.a.format(instant2)) == null) {
                    str6 = "n/a (bundled in the APK)";
                }
                veiVarB5.add(new j89("Last modified", str6));
                str7 = rexVar.f;
                if (str7 != null) {
                    veiVarB5.add(new j89("Localized variant", str7));
                }
                if (!arrayList3.isEmpty()) {
                    veiVarB5.add(new j89("Other variants cached", CollectionsKt.b0(arrayList3, null, null, null, null, 63)));
                }
                str8 = bppVar.g;
                if (str8 != null) {
                    veiVarB5.add(new j89("Visibility", str8));
                }
                veiVarB3.addAll(a.a(veiVarB5));
                veiVarB6 = a.b();
                if (bppVar.m) {
                    str9 = "yes";
                } else {
                    str9 = "no";
                }
                veiVarB6.add(new j89("Autocomposite", str9));
                num = bppVar.d;
                if (num != null) {
                    veiVarB6.add(new j89("Style spec version", String.valueOf(num.intValue())));
                }
                veiVarB6.add(new j89("Layers", jdk.a(bppVar.o)));
                i9 = bppVar.p;
                if (i9 > 0) {
                    veiVarB6.add(new j89("Hidden layers", String.valueOf(i9)));
                }
                i10 = bppVar.q;
                if (i10 > 0) {
                    veiVarB6.add(new j89("Studio layer groups", String.valueOf(i10)));
                }
                it2 = bppVar.n.iterator();
                while (it2.hasNext()) {
                    zop zopVar = (zop) it2.next();
                    String str18 = zopVar.a;
                    str12 = zopVar.b;
                    if (str12 == null) {
                        str12 = "unknown";
                    }
                    Iterator it9 = it2;
                    String strK = u.k("Source \"", str18, "\" (", str12, ")");
                    sb = new StringBuilder(qej.Z(zopVar.f, zopVar.g));
                    str13 = zopVar.c;
                    if (str13 != null) {
                        sb.append(", ".concat(str13));
                    }
                    for (it3 = zopVar.e.iterator(); it3.hasNext(); it3 = it3) {
                        sb.append(", " + ((String) it3.next()));
                    }
                    veiVarB6.add(new j89(strK, sb.toString()));
                    it2 = it9;
                }
                if (!bppVar.a().isEmpty()) {
                    veiVarB6.add(new j89("Decomposes into", CollectionsKt.b0(bppVar.a(), null, null, null, null, 63)));
                }
                veiVarB6.add(new j89("Source layers", CollectionsKt.b0(CollectionsKt.F0(8, bppVar.s), null, null, null, new o0x((byte) 19), 31)));
                str10 = bppVar.k;
                if (str10 != null) {
                    veiVarB6.add(new j89("Glyphs", str10));
                }
                str11 = bppVar.j;
                if (str11 != null) {
                    veiVarB6.add(new j89("Sprite", str11));
                }
                for (o2l o2lVar : bppVar.l) {
                    veiVarB6.add(new j89(o2lVar.a, o2lVar.b));
                }
                veiVarB3.addAll(a.a(veiVarB6));
                veiVarB3.addAll(a.c(new j89("Downloaded as an offline style pack", list.isEmpty() ? "no" : "yes — ".concat(CollectionsKt.b0(list, null, null, null, null, 63)))));
                if (str15 != null) {
                    veiVarB3.add(new j89("Parse error", str15, l9a.Error));
                }
                tfg tfgVarC1 = isg.c0(a.a(veiVarB3));
                if (str15 != null) {
                    h8xVar2 = h8x.Empty;
                } else if (rexVar.a()) {
                    h8xVar2 = h8x.Incomplete;
                } else {
                    h8xVar2 = h8x.Complete;
                }
                arrayList8.add(new ua4(r24, str16, r26, tfgVarC1, h8xVar2, Action.FILE_ATTRIBUTE, tfgVarC0));
                th2 = th;
                arrayList4 = arrayList;
                it4 = it5;
                wdkVar = wdkVar2;
                e6xVar = e6xVar2;
                arrayList5 = arrayList9;
                arrayList6 = arrayList12;
                kexVar = kexVar3;
                arrayList7 = arrayList13;
            }
            r26 = str5;
            veiVarB3 = a.b();
            veiVarB3.add(new j89(HttpHeaders.Names.ORIGIN, rexVar.a.getLabel()));
            veiVarB4 = a.b();
            if (rexVar.b().isEmpty()) {
                veiVarB4.add(new j89("Style id", "not declared, and the file name does not encode one", l9a.Caution));
            } else {
                it = rexVar.b().iterator();
                while (it.hasNext()) {
                    tex texVar4 = (tex) it.next();
                    y9g y9gVar2 = texVar4.a;
                    nfx nfxVar2 = texVar4.b;
                    Iterator it10 = it;
                    veiVarB4.add(new j89(rr4.l("Id ", y9gVar2.getLabel()), nfxVar2.b()));
                    veiVarB4.add(qej.U("Studio (" + texVar4.a.getLabel() + ")", nfxVar2));
                    it = it10;
                }
                if (rexVar.a()) {
                    veiVarB4.add(new j89("Why they differ", "Expected on a non-production flavor. CopyMapboxStyleToCache writes the bundled alltrails.json asset into the cache under this flavor's style id, so the file name says one style while the contents say the production one. It stops disagreeing once loadVectorStyle fetches the real style over the network.", l9a.Caution));
                }
            }
            veiVarB3.addAll(a.a(veiVarB4));
            veiVarB3.add(new j89(CookieHeaderNames.PATH, rexVar.c));
            veiVarB5 = a.b();
            l = rexVar.d;
            arrayList3 = rexVar.g;
            if (l != null) {
                veiVarB5.add(new j89("Size", jdk.d(l.longValue())));
            }
            instant2 = rexVar.e;
            if (instant2 != null) {
                str6 = "n/a (bundled in the APK)";
            } else {
                str6 = "n/a (bundled in the APK)";
            }
            veiVarB5.add(new j89("Last modified", str6));
            str7 = rexVar.f;
            if (str7 != null) {
                veiVarB5.add(new j89("Localized variant", str7));
            }
            if (!arrayList3.isEmpty()) {
                veiVarB5.add(new j89("Other variants cached", CollectionsKt.b0(arrayList3, null, null, null, null, 63)));
            }
            str8 = bppVar.g;
            if (str8 != null) {
                veiVarB5.add(new j89("Visibility", str8));
            }
            veiVarB3.addAll(a.a(veiVarB5));
            veiVarB6 = a.b();
            if (bppVar.m) {
                str9 = "yes";
            } else {
                str9 = "no";
            }
            veiVarB6.add(new j89("Autocomposite", str9));
            num = bppVar.d;
            if (num != null) {
                veiVarB6.add(new j89("Style spec version", String.valueOf(num.intValue())));
            }
            veiVarB6.add(new j89("Layers", jdk.a(bppVar.o)));
            i9 = bppVar.p;
            if (i9 > 0) {
                veiVarB6.add(new j89("Hidden layers", String.valueOf(i9)));
            }
            i10 = bppVar.q;
            if (i10 > 0) {
                veiVarB6.add(new j89("Studio layer groups", String.valueOf(i10)));
            }
            it2 = bppVar.n.iterator();
            while (it2.hasNext()) {
                zop zopVar2 = (zop) it2.next();
                String str19 = zopVar2.a;
                str12 = zopVar2.b;
                if (str12 == null) {
                    str12 = "unknown";
                }
                Iterator it11 = it2;
                String strK2 = u.k("Source \"", str19, "\" (", str12, ")");
                sb = new StringBuilder(qej.Z(zopVar2.f, zopVar2.g));
                str13 = zopVar2.c;
                if (str13 != null) {
                    sb.append(", ".concat(str13));
                }
                while (it3.hasNext()) {
                    sb.append(", " + ((String) it3.next()));
                }
                veiVarB6.add(new j89(strK2, sb.toString()));
                it2 = it11;
            }
            if (!bppVar.a().isEmpty()) {
                veiVarB6.add(new j89("Decomposes into", CollectionsKt.b0(bppVar.a(), null, null, null, null, 63)));
            }
            veiVarB6.add(new j89("Source layers", CollectionsKt.b0(CollectionsKt.F0(8, bppVar.s), null, null, null, new o0x((byte) 19), 31)));
            str10 = bppVar.k;
            if (str10 != null) {
                veiVarB6.add(new j89("Glyphs", str10));
            }
            str11 = bppVar.j;
            if (str11 != null) {
                veiVarB6.add(new j89("Sprite", str11));
            }
            while (r4.hasNext()) {
                veiVarB6.add(new j89(o2lVar.a, o2lVar.b));
            }
            veiVarB3.addAll(a.a(veiVarB6));
            veiVarB3.addAll(a.c(new j89("Downloaded as an offline style pack", list.isEmpty() ? "no" : "yes — ".concat(CollectionsKt.b0(list, null, null, null, null, 63)))));
            if (str15 != null) {
                veiVarB3.add(new j89("Parse error", str15, l9a.Error));
            }
            tfg tfgVarC2 = isg.c0(a.a(veiVarB3));
            if (str15 != null) {
                h8xVar2 = h8x.Empty;
            } else if (rexVar.a()) {
                h8xVar2 = h8x.Incomplete;
            } else {
                h8xVar2 = h8x.Complete;
            }
            arrayList8.add(new ua4(r24, str16, r26, tfgVarC2, h8xVar2, Action.FILE_ATTRIBUTE, tfgVarC0));
            th2 = th;
            arrayList4 = arrayList;
            it4 = it5;
            wdkVar = wdkVar2;
            e6xVar = e6xVar2;
            arrayList5 = arrayList9;
            arrayList6 = arrayList12;
            kexVar = kexVar3;
            arrayList7 = arrayList13;
        }
        wdk wdkVar3 = wdkVar;
        e6x e6xVar3 = e6xVar;
        ArrayList arrayList14 = arrayList5;
        kex kexVar4 = kexVar;
        ArrayList arrayList15 = arrayList6;
        ArrayList arrayList16 = arrayList7;
        ArrayList arrayList17 = new ArrayList(jz4.q(10, arrayList16));
        Iterator it12 = arrayList16.iterator();
        while (true) {
            str = "Mapbox-owned — not in the AllTrails Studio account";
            if (!it12.hasNext()) {
                break;
            }
            ety etyVar = (ety) it12.next();
            etyVar.getClass();
            Integer num2 = etyVar.e;
            String str20 = etyVar.a;
            ArrayList arrayList18 = arrayList16;
            String str21 = etyVar.a;
            List list2 = etyVar.g;
            ArrayList arrayList19 = etyVar.b;
            if (arrayList19.isEmpty()) {
                arrayList2 = arrayList19;
                strH = "not referenced by any style on this device";
            } else {
                arrayList2 = arrayList19;
                strH = d6e.h(arrayList2.size(), "referenced by ", " style file(s)");
            }
            tfg tfgVarC3 = isg.c0(w52.v(new String[]{str20, etyVar.a(), rr4.l("com.mapbox.maps.experimental.tileset.maxzoom.", str20)}));
            if (etyVar.c()) {
                obj2 = "STALE DOWNLOAD";
            } else {
                if (num2 != 0) {
                    obj2 = th;
                } else {
                    obj2 = "NO ZOOM CAP";
                }
                veiVarB2 = a.b();
                strA = etyVar.a();
                if (strA == null) {
                    j89Var2 = new j89("Studio", "Mapbox-owned — not in the AllTrails Studio account", l9a.Caution);
                } else {
                    j89Var2 = new j89("Studio", strA);
                }
                veiVarB2.add(j89Var2);
                if (num2 != 0) {
                    strF = fbu.f(num2.intValue(), "z");
                } else {
                    strF = "no cap applied — features from this tileset can drop out at high zoom";
                }
                if (num2 != 0) {
                    l9aVar3 = l9a.Normal;
                } else {
                    l9aVar3 = l9a.Caution;
                }
                veiVarB2.add(new j89("Applied maxzoom cap", strF, l9aVar3));
                veiVarB2.add(new j89("Cap setting key", rr4.l("com.mapbox.maps.experimental.tileset.maxzoom.", str20)));
                veiVarB2.add(new j89("Declared in style sources", qej.Z(etyVar.c, etyVar.d)));
                strB0 = CollectionsKt.b0(arrayList2, null, null, null, null, 63);
                if (strB0.length() == 0) {
                    strB0 = "no style on this device";
                }
                if (arrayList2.isEmpty()) {
                    l9aVar4 = l9a.Caution;
                } else {
                    l9aVar4 = l9a.Normal;
                }
                veiVarB2.add(new j89("Referenced by", strB0, l9aVar4));
                ctyVar = etyVar.f;
                if (ctyVar == null) {
                    listJ = a.c(new j89("Downloaded tiles", "none on disk"));
                } else {
                    listJ = iz4.j(new j89("Downloaded tiles", jdk.d(ctyVar.b)), new j89("Files on disk", jdk.a(ctyVar.c)), new j89("Tile store path", ctyVar.a));
                }
                veiVarB2.addAll(listJ);
                if (!list2.isEmpty()) {
                    veiVarB2.add(new j89("~ Source layer name match", CollectionsKt.b0(list2, null, null, null, null, 63)));
                }
                tfg tfgVarC4 = isg.c0(a.a(veiVarB2));
                if (etyVar.c()) {
                    h8xVar = h8x.Empty;
                } else if (etyVar.b()) {
                    h8xVar = h8x.Complete;
                } else {
                    h8xVar = h8x.Incomplete;
                }
                arrayList17.add(new ua4(str21, strH, obj2, tfgVarC4, h8xVar, null, tfgVarC3));
                it12 = it12;
                arrayList16 = arrayList18;
            }
            veiVarB2 = a.b();
            strA = etyVar.a();
            if (strA == null) {
                j89Var2 = new j89("Studio", "Mapbox-owned — not in the AllTrails Studio account", l9a.Caution);
            } else {
                j89Var2 = new j89("Studio", strA);
            }
            veiVarB2.add(j89Var2);
            if (num2 != 0) {
                strF = fbu.f(num2.intValue(), "z");
            } else {
                strF = "no cap applied — features from this tileset can drop out at high zoom";
            }
            if (num2 != 0) {
                l9aVar3 = l9a.Normal;
            } else {
                l9aVar3 = l9a.Caution;
            }
            veiVarB2.add(new j89("Applied maxzoom cap", strF, l9aVar3));
            veiVarB2.add(new j89("Cap setting key", rr4.l("com.mapbox.maps.experimental.tileset.maxzoom.", str20)));
            veiVarB2.add(new j89("Declared in style sources", qej.Z(etyVar.c, etyVar.d)));
            strB0 = CollectionsKt.b0(arrayList2, null, null, null, null, 63);
            if (strB0.length() == 0) {
                strB0 = "no style on this device";
            }
            if (arrayList2.isEmpty()) {
                l9aVar4 = l9a.Caution;
            } else {
                l9aVar4 = l9a.Normal;
            }
            veiVarB2.add(new j89("Referenced by", strB0, l9aVar4));
            ctyVar = etyVar.f;
            if (ctyVar == null) {
                listJ = a.c(new j89("Downloaded tiles", "none on disk"));
            } else {
                listJ = iz4.j(new j89("Downloaded tiles", jdk.d(ctyVar.b)), new j89("Files on disk", jdk.a(ctyVar.c)), new j89("Tile store path", ctyVar.a));
            }
            veiVarB2.addAll(listJ);
            if (!list2.isEmpty()) {
                veiVarB2.add(new j89("~ Source layer name match", CollectionsKt.b0(list2, null, null, null, null, 63)));
            }
            tfg tfgVarC5 = isg.c0(a.a(veiVarB2));
            if (etyVar.c()) {
                h8xVar = h8x.Empty;
            } else if (etyVar.b()) {
                h8xVar = h8x.Complete;
            } else {
                h8xVar = h8x.Incomplete;
            }
            arrayList17.add(new ua4(str21, strH, obj2, tfgVarC5, h8xVar, null, tfgVarC3));
            it12 = it12;
            arrayList16 = arrayList18;
        }
        ArrayList arrayList20 = arrayList16;
        List listF0 = CollectionsKt.F0(40, arrayList8);
        List listF1 = CollectionsKt.F0(60, arrayList17);
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it13 = arrayList.iterator();
            i = 0;
            while (it13.hasNext()) {
                List list3 = listF0;
                if (((rex) it13.next()).a == kfx.BundledAsset && (i = i + 1) < 0) {
                    iz4.o();
                    throw th;
                }
                listF0 = list3;
            }
        }
        List list4 = listF0;
        ArrayList arrayList21 = new ArrayList();
        Iterator it14 = arrayList.iterator();
        while (it14.hasNext()) {
            Object next = it14.next();
            List list5 = listF1;
            Iterator it15 = it14;
            if (((rex) next).a == kfx.CachedStyle) {
                arrayList21.add(next);
            }
            listF1 = list5;
            it14 = it15;
        }
        List list6 = listF1;
        if (arrayList.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it16 = arrayList.iterator();
            i2 = 0;
            while (it16.hasNext()) {
                if (((rex) it16.next()).h.m && (i2 = i2 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
            }
        }
        ArrayList arrayList22 = new ArrayList();
        for (Object obj3 : arrayList20) {
            ArrayList arrayList23 = arrayList21;
            int i11 = i2;
            if (!((ety) obj3).b.isEmpty()) {
                arrayList22.add(obj3);
            }
            arrayList21 = arrayList23;
            i2 = i11;
        }
        ArrayList arrayList24 = arrayList21;
        int i12 = i2;
        if (arrayList22.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it17 = arrayList22.iterator();
            i3 = 0;
            while (it17.hasNext()) {
                if (((ety) it17.next()).e != null && (i3 = i3 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
            }
        }
        ArrayList arrayList25 = new ArrayList();
        for (Object obj4 : arrayList20) {
            ArrayList arrayList26 = arrayList22;
            if (((ety) obj4).b()) {
                arrayList25.add(obj4);
            }
            arrayList22 = arrayList26;
        }
        ArrayList arrayList27 = arrayList22;
        Iterator it18 = arrayList25.iterator();
        long j = 0;
        while (it18.hasNext()) {
            cty ctyVar2 = ((ety) it18.next()).f;
            ArrayList arrayList28 = arrayList25;
            Iterator it19 = it18;
            j += ctyVar2 != null ? ctyVar2.b : 0L;
            arrayList25 = arrayList28;
            it18 = it19;
        }
        ArrayList arrayList29 = arrayList25;
        if (arrayList14.isEmpty()) {
            i4 = 0;
        } else {
            Iterator it20 = arrayList14.iterator();
            i4 = 0;
            while (it20.hasNext()) {
                if (((lfx) it20.next()).i != null && (i4 = i4 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
            }
        }
        if (arrayList15.isEmpty()) {
            i5 = 0;
        } else {
            Iterator it21 = arrayList15.iterator();
            i5 = 0;
            while (it21.hasNext()) {
                if (((t3b) it21.next()).b() && (i5 = i5 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
            }
        }
        if (arrayList15.isEmpty()) {
            i6 = 0;
        } else {
            Iterator it22 = arrayList15.iterator();
            i6 = 0;
            while (it22.hasNext()) {
                Iterator it23 = it22;
                t3b t3bVar = (t3b) it22.next();
                int i13 = i;
                String str22 = t3bVar.c;
                if (str22 != null && !str22.equals(t3bVar.b) && (i6 = i6 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
                i = i13;
                it22 = it23;
            }
        }
        int i14 = i;
        if (arrayList.isEmpty()) {
            i7 = 0;
        } else {
            Iterator it24 = arrayList.iterator();
            i7 = 0;
            while (it24.hasNext()) {
                if (((rex) it24.next()).a() && (i7 = i7 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
            }
        }
        int size = scj.x(kexVar4).size();
        int i15 = i7;
        kex kexVar5 = kexVar4;
        String str23 = jdk.a.format(kexVar5.a);
        str23.getClass();
        l9a l9aVar5 = l9a.Normal;
        z4x z4xVar = new z4x("Snapshot taken", str23, l9aVar5);
        z4x z4xVar2 = new z4x("Bundled asset styles", String.valueOf(i14), l9aVar5);
        int size2 = arrayList24.size();
        if (arrayList24.isEmpty()) {
            i8 = 0;
        } else {
            Iterator it25 = arrayList24.iterator();
            i8 = 0;
            while (it25.hasNext()) {
                z4x z4xVar3 = z4xVar2;
                if (((rex) it25.next()).f != null && (i8 = i8 + 1) < 0) {
                    iz4.o();
                    throw th;
                }
                z4xVar2 = z4xVar3;
            }
        }
        z4x z4xVar4 = z4xVar2;
        l9a l9aVar6 = l9a.Normal;
        z4x z4xVar5 = new z4x("Cached style files", size2 + " (" + i8 + " localized)", l9aVar6);
        z4x z4xVar6 = new z4x("Autocomposite styles", String.valueOf(i12), l9aVar6);
        z4x z4xVar7 = new z4x("Distinct tilesets referenced", String.valueOf(arrayList27.size()), l9aVar6);
        z4x z4xVar8 = new z4x("Tilesets with a maxzoom cap applied", i3 + " of " + arrayList27.size(), i3 < arrayList27.size() ? l9a.Caution : l9aVar6);
        z4x z4xVar9 = new z4x("Tilesets downloaded", arrayList29.size() + " (" + jdk.d(j) + ")", l9aVar6);
        z4x z4xVar10 = new z4x("Style packs downloaded", String.valueOf(arrayList14.size()), l9aVar6);
        z4x z4xVar11 = new z4x("Style packs matched to a style file", i4 + " of " + arrayList14.size(), i4 < arrayList14.size() ? l9a.Caution : l9aVar6);
        z4x z4xVar12 = new z4x("Expected base map styles cached", i5 + " of " + arrayList15.size(), i5 < arrayList15.size() ? l9a.Caution : l9aVar6);
        z4x z4xVar13 = new z4x("Experiment-overridden style ids", String.valueOf(i6), i6 > 0 ? l9a.Caution : l9aVar6);
        z4x z4xVar14 = new z4x("Style id disagreements", String.valueOf(i15), i15 > 0 ? l9a.Caution : l9aVar6);
        z4x z4xVar15 = new z4x("Duplicate style packs for one style", String.valueOf(size), size > 0 ? l9a.Caution : l9aVar6);
        z4x z4xVar16 = new z4x("Total tileset bytes on disk", jdk.a(j), l9aVar6);
        Integer num3 = kexVar5.f;
        if (num3 == null || (strValueOf = String.valueOf(num3.intValue())) == null) {
            strValueOf = "no style pack recorded one";
        }
        tfg tfgVarC6 = isg.c0(iz4.j(z4xVar, z4xVar4, z4xVar5, z4xVar6, z4xVar7, z4xVar8, z4xVar9, z4xVar10, z4xVar11, z4xVar12, z4xVar13, z4xVar14, z4xVar15, z4xVar16, new z4x("Observed tile server port", strValueOf, l9aVar6)));
        ArrayList arrayList30 = new ArrayList(jz4.q(10, arrayList15));
        Iterator it26 = arrayList15.iterator();
        while (it26.hasNext()) {
            t3b t3bVar2 = (t3b) it26.next();
            t3bVar2.getClass();
            String str24 = t3bVar2.d;
            String str25 = t3bVar2.c;
            String str26 = t3bVar2.b;
            String str27 = t3bVar2.a;
            nfx nfxVarA = t3bVar2.a();
            tfg tfgVarC7 = isg.c0(w52.v(new String[]{str27, str26, nfxVarA != null ? nfxVarA.a() : th, str24}));
            ?? r37 = t3bVar2.b() ? th : "NOT CACHED";
            vei veiVarB8 = a.b();
            Iterator it27 = it26;
            veiVarB8.add(qej.U("Studio (expected id)", t3bVar2.a()));
            veiVarB8.add(new j89("Expected id source", (str25 == null || str25.equals(str26)) ? "ConfigurationData default" : d6e.B("Amplitude override (default is ", str25, ")"), (str25 == null || str25.equals(str26)) ? l9a.Normal : l9a.Caution));
            veiVarB8.add(new j89("Expected cache file", str24));
            veiVarB8.add(new j89("Cached for online rendering", t3bVar2.b() ? "yes — ".concat(CollectionsKt.b0(t3bVar2.e, null, null, null, null, 63)) : "no — will be fetched on the next map render", t3bVar2.b() ? l9a.Normal : l9a.Caution));
            int i16 = t3bVar2.f;
            veiVarB8.add(new j89("Downloaded as an offline style pack", i16 > 0 ? d6e.h(i16, "yes — ", " pack(s)") : "no"));
            arrayList30.add(new ua4(str27, str26, r37, isg.c0(a.a(veiVarB8)), t3bVar2.b() ? h8x.Complete : h8x.Empty, "expected id", tfgVarC7));
            it26 = it27;
        }
        tfg tfgVarC8 = isg.c0(arrayList30);
        tfg tfgVarC9 = isg.c0(list4);
        int size3 = arrayList8.size() - list4.size();
        int i17 = size3 < 0 ? 0 : size3;
        tfg tfgVarC10 = isg.c0(list6);
        int size4 = arrayList17.size() - list6.size();
        int i18 = size4 < 0 ? 0 : size4;
        ArrayList arrayList31 = new ArrayList(jz4.q(10, arrayList14));
        Iterator it28 = arrayList14.iterator();
        while (it28.hasNext()) {
            lfx lfxVar = (lfx) it28.next();
            lfxVar.getClass();
            kfx kfxVar = lfxVar.j;
            String str28 = lfxVar.b;
            String str29 = lfxVar.i;
            nfx nfxVar3 = lfxVar.k;
            long j2 = lfxVar.e;
            String str30 = lfxVar.c;
            kex kexVar6 = kexVar5;
            ArrayList arrayList32 = arrayList31;
            long j3 = lfxVar.f;
            String strB = nfxVar3 != null ? nfxVar3.b() : str28;
            Iterator it29 = it28;
            String str31 = lfxVar.a;
            tfg tfgVarC11 = isg.c0(w52.v(new String[]{nfxVar3 != null ? nfxVar3.b() : th, nfxVar3 != null ? nfxVar3.a() : th, str28, str30}));
            if (str29 == null) {
                str2 = "NO MATCHING FILE";
            } else {
                if (kfxVar == kfx.BundledAsset) {
                    str2 = "SERVED VIA LOCALHOST";
                } else {
                    r28 = th;
                }
                veiVarB = a.b();
                if (nfxVar3 != 0) {
                    A = nfxVar3.a();
                } else {
                    A = th;
                }
                if (A == 0) {
                    j89Var = new j89("Studio", str, l9a.Caution);
                } else {
                    j89Var = new j89("Studio", A);
                }
                veiVarB.add(j89Var);
                veiVarB.add(new j89("Served from file", str28));
                if (str29 != null) {
                    if (kfxVar != 0) {
                        label = kfxVar.getLabel();
                    } else {
                        label = th;
                    }
                    strJ = u.j(str29, " (", label, ")");
                } else {
                    strJ = "none — the file this pack was built from is gone";
                }
                if (str29 == null) {
                    l9aVar = l9a.Caution;
                } else {
                    l9aVar = l9a.Normal;
                }
                String str32 = str;
                veiVarB.add(new j89("Matched style file", strJ, l9aVar));
                if (str30 == null) {
                    str30 = "not recorded";
                }
                veiVarB.add(new j89("Layer uid (pack metadata)", str30));
                str3 = (String) djk.a(str28).c;
                if (str3 != null) {
                    veiVarB.add(new j89("Localized variant", str3));
                }
                String strB2 = d6e.B(jdk.a(j3), " / ", jdk.a(j2));
                if (j3 < j2) {
                    l9aVar2 = l9a.Caution;
                } else {
                    l9aVar2 = l9a.Normal;
                }
                j89 j89Var3 = new j89("Resources", strB2, l9aVar2);
                j89 j89Var4 = new j89("Complete", jdk.b(j3, j2));
                j89 j89Var5 = new j89("Tile store size", jdk.d(lfxVar.g));
                instant = lfxVar.h;
                if (instant != null || (str4 = jdk.a.format(instant)) == null) {
                    str4 = "none";
                }
                veiVarB.addAll(iz4.j(j89Var3, j89Var4, j89Var5, new j89("Expires", str4), new j89("Glyphs", lfxVar.d)));
                arrayList32.add(new ua4(strB, str31, r28, isg.c0(a.a(veiVarB)), jdk.c(j3, j2), "style uri", tfgVarC11));
                arrayList31 = arrayList32;
                kexVar5 = kexVar6;
                it28 = it29;
                str = str32;
            }
            r28 = str2;
            veiVarB = a.b();
            if (nfxVar3 != 0) {
                A = nfxVar3.a();
            } else {
                A = th;
            }
            if (A == 0) {
                j89Var = new j89("Studio", str, l9a.Caution);
            } else {
                j89Var = new j89("Studio", A);
            }
            veiVarB.add(j89Var);
            veiVarB.add(new j89("Served from file", str28));
            if (str29 != null) {
                if (kfxVar != 0) {
                    label = kfxVar.getLabel();
                } else {
                    label = th;
                }
                strJ = u.j(str29, " (", label, ")");
            } else {
                strJ = "none — the file this pack was built from is gone";
            }
            if (str29 == null) {
                l9aVar = l9a.Caution;
            } else {
                l9aVar = l9a.Normal;
            }
            String str33 = str;
            veiVarB.add(new j89("Matched style file", strJ, l9aVar));
            if (str30 == null) {
                str30 = "not recorded";
            }
            veiVarB.add(new j89("Layer uid (pack metadata)", str30));
            str3 = (String) djk.a(str28).c;
            if (str3 != null) {
                veiVarB.add(new j89("Localized variant", str3));
            }
            String strB3 = d6e.B(jdk.a(j3), " / ", jdk.a(j2));
            if (j3 < j2) {
                l9aVar2 = l9a.Caution;
            } else {
                l9aVar2 = l9a.Normal;
            }
            j89 j89Var6 = new j89("Resources", strB3, l9aVar2);
            j89 j89Var7 = new j89("Complete", jdk.b(j3, j2));
            j89 j89Var8 = new j89("Tile store size", jdk.d(lfxVar.g));
            instant = lfxVar.h;
            if (instant != null) {
                str4 = "none";
            } else {
                str4 = "none";
            }
            veiVarB.addAll(iz4.j(j89Var6, j89Var7, j89Var8, new j89("Expires", str4), new j89("Glyphs", lfxVar.d)));
            arrayList32.add(new ua4(strB, str31, r28, isg.c0(a.a(veiVarB)), jdk.c(j3, j2), "style uri", tfgVarC11));
            arrayList31 = arrayList32;
            kexVar5 = kexVar6;
            it28 = it29;
            str = str33;
        }
        kex kexVar7 = kexVar5;
        tfg tfgVarC12 = isg.c0(arrayList31);
        ArrayList arrayList33 = kexVar7.b;
        ArrayList<rex> arrayList34 = new ArrayList();
        for (Object obj5 : arrayList33) {
            if (((rex) obj5).a()) {
                arrayList34.add(obj5);
            }
        }
        ArrayList arrayList35 = new ArrayList(jz4.q(10, arrayList34));
        for (rex rexVar2 : arrayList34) {
            String strB1 = CollectionsKt.b0(rexVar2.b(), null, null, null, new o0x((byte) 21), 31);
            arrayList35.add(rexVar2.b + ": " + strB1);
        }
        tfg tfgVarC13 = isg.c0(arrayList35);
        tfg tfgVarC14 = isg.c0(scj.x(kexVar7));
        ArrayList arrayList36 = kexVar7.d;
        ArrayList<lfx> arrayList37 = new ArrayList();
        for (Object obj6 : arrayList36) {
            if (((lfx) obj6).i == null) {
                arrayList37.add(obj6);
            }
        }
        ArrayList arrayList38 = new ArrayList(jz4.q(10, arrayList37));
        for (lfx lfxVar2 : arrayList37) {
            StringBuilder sbW = rr4.w(lfxVar2.b, " — ", lfxVar2.a, " (", jdk.d(lfxVar2.g));
            sbW.append(")");
            arrayList38.add(sbW.toString());
        }
        tfg tfgVarC15 = isg.c0(arrayList38);
        ArrayList arrayList39 = kexVar7.d;
        ArrayList<lfx> arrayList40 = new ArrayList();
        for (Object obj7 : arrayList39) {
            lfx lfxVar3 = (lfx) obj7;
            if (lfxVar3.j == kfx.BundledAsset && StringsKt.L(lfxVar3.a, "/style/", false)) {
                arrayList40.add(obj7);
            }
        }
        ArrayList arrayList41 = new ArrayList(jz4.q(10, arrayList40));
        for (lfx lfxVar4 : arrayList40) {
            arrayList41.add(lfxVar4.b + " — bundled asset fetched over " + lfxVar4.a);
        }
        tfg tfgVarC16 = isg.c0(arrayList41);
        ArrayList arrayList42 = kexVar7.c;
        ArrayList<ety> arrayList43 = new ArrayList();
        for (Object obj8 : arrayList42) {
            ety etyVar2 = (ety) obj8;
            if (!etyVar2.b.isEmpty() && etyVar2.e == null) {
                arrayList43.add(obj8);
            }
        }
        ArrayList arrayList44 = new ArrayList(jz4.q(10, arrayList43));
        for (ety etyVar3 : arrayList43) {
            arrayList44.add(etyVar3.a + " — referenced by " + CollectionsKt.b0(etyVar3.b, null, null, null, null, 63) + ", no cap at " + rr4.l("com.mapbox.maps.experimental.tileset.maxzoom.", etyVar3.a));
        }
        tfg tfgVarC17 = isg.c0(arrayList44);
        ArrayList arrayList45 = kexVar7.c;
        ArrayList<ety> arrayList46 = new ArrayList();
        for (Object obj9 : arrayList45) {
            if (((ety) obj9).c()) {
                arrayList46.add(obj9);
            }
        }
        ArrayList arrayList47 = new ArrayList(jz4.q(10, arrayList46));
        for (ety etyVar4 : arrayList46) {
            String str34 = etyVar4.a;
            cty ctyVar3 = etyVar4.f;
            ?? D = ctyVar3 != null ? jdk.d(ctyVar3.b) : th;
            if (D == 0) {
                D = "";
            }
            arrayList47.add(str34 + " — " + D + " at " + (ctyVar3 != null ? ctyVar3.a : th));
        }
        lex lexVar = new lex(tfgVarC6, "Everything below was read from files already on this device. Nothing was fetched.\n\nMapbox autocomposite merges every tileset listed in sources.composite.url into a single source named \"composite\". The style document never records which tileset supplies which source-layer, so zoom ranges are shown on source-layer rows; tileset rows show only zoom caps and on-disk size.\n\nA \"~\" marks a guess, not data from Mapbox: the tileset id ends with a source-layer's name, which is a naming coincidence.", tfgVarC8, tfgVarC9, i17, tfgVarC10, i18, tfgVarC12, tfgVarC13, tfgVarC14, tfgVarC15, tfgVarC16, tfgVarC17, isg.c0(arrayList47), isg.c0(scj.H(kexVar7)), isg.c0(kexVar7.g), "");
        lex lexVar2 = new lex(lexVar.a, lexVar.b, lexVar.c, lexVar.d, lexVar.e, lexVar.f, lexVar.g, lexVar.h, lexVar.i, lexVar.j, lexVar.k, lexVar.l, lexVar.m, lexVar.n, lexVar.o, lexVar.p, gfj.W(lexVar, arrayList8, arrayList17));
        e6xVar3.m(th, new mex(false, lexVar2));
        if (this.k) {
            wdkVar3.c.a(lexVar2.q);
        }
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new q93(this.l, (Serializable) obj2, this.k, continuation, (byte) 0);
            case 1:
                return new q93(this.l, (Serializable) obj2, this.k, continuation, (byte) 1);
            case 2:
                return new q93(this.i, (Function1) this.l, (Function1) obj2, this.k, continuation, (byte) 2);
            case 3:
                return new q93(this.i, (xh) this.l, (lag) obj2, this.k, continuation, (byte) 3);
            case 4:
                return new q93(this.l, this.k, obj2, continuation, (byte) 4);
            case 5:
                return new q93((Function1) this.l, this.i, this.k, (uhl) obj2, continuation);
            case 6:
                return new q93(this.k, this.l, obj2, continuation, (byte) 6);
            case 7:
                return new q93(this.l, (Serializable) obj2, this.k, continuation, (byte) 7);
            case 8:
                return new q93(this.k, this.l, obj2, continuation, (byte) 8);
            case 9:
                return new q93(this.l, this.k, obj2, continuation, (byte) 9);
            case 10:
                return new q93(this.l, (Serializable) obj2, this.k, continuation, (byte) 10);
            case 11:
                return new q93(this.l, this.k, obj2, continuation, (byte) 11);
            case 12:
                return new q93((wdk) obj2, this.k, continuation, (byte) 12);
            case 13:
                return new q93((wdk) obj2, this.k, continuation, HttpConstants.CR);
            case 14:
                return new q93(this.l, (Serializable) obj2, this.k, continuation, (byte) 14);
            case 15:
                q93 q93Var = new q93((yko) this.l, (lad) obj2, continuation);
                q93Var.k = ((Boolean) obj).booleanValue();
                return q93Var;
            case 16:
                return new q93(this.k, this.l, obj2, continuation, (byte) 16);
            case 17:
                return new q93((ilq) this.l, this.i, (rmq) obj2, this.k, continuation);
            case 18:
                return new q93(this.l, this.k, obj2, continuation, (byte) 18);
            default:
                return new q93(this.l, this.k, obj2, continuation, (byte) 19);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((q93) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((q93) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0339  */
    /* JADX WARN: Code duplicated, block: B:170:0x036c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0373  */
    /* JADX WARN: Code duplicated, block: B:176:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:179:0x0421  */
    /* JADX WARN: Code duplicated, block: B:180:0x042b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0458  */
    /* JADX WARN: Code duplicated, block: B:186:0x047b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x047d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0481  */
    /* JADX WARN: Code duplicated, block: B:190:0x0484  */
    /* JADX WARN: Code duplicated, block: B:192:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x048a  */
    /* JADX WARN: Code duplicated, block: B:194:0x048f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0492  */
    /* JADX WARN: Code duplicated, block: B:196:0x0495  */
    /* JADX WARN: Code duplicated, block: B:198:0x0499 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x049b  */
    /* JADX WARN: Code duplicated, block: B:200:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:208:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Instruction removed from duplicated block: B:171:0x0373, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:180:0x042b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        float f;
        Object objB;
        mr5 mr5Var;
        Long lValueOf;
        int i;
        int i2;
        ArrayList arrayList;
        List listJ;
        String str;
        Instant instant;
        ArrayList arrayList2;
        String str2;
        String str3;
        vei veiVarB;
        Collection collectionJ;
        Instant instant2;
        String str4;
        oik oikVar;
        StringBuilder sb;
        Long l;
        j89 j89Var;
        String str5;
        String str6;
        Object objI;
        Object obj2;
        String str7;
        Long l2;
        String str8;
        un0 un0Var;
        oig oigVar;
        Double dValueOf;
        byte b = this.h;
        Object obj3 = this.j;
        Throwable th = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    boolean z2 = this.k;
                    this.i = true;
                    if (((r93) this.l).c.f((ggc) obj3, z2, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    k98 k98Var = ((thc) this.l).a;
                    lfc lfcVar = new lfc((ggc) obj3, this.k, (Continuation) null);
                    this.i = true;
                    if (jq6.x(k98Var, lfcVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                boolean z4 = this.k;
                Function1 function1 = (Function1) obj3;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z5 = this.i;
                Function1 function2 = (Function1) this.l;
                if (z5) {
                    Boolean bool = Boolean.FALSE;
                    function2.invoke(bool);
                    function1.invoke(bool);
                } else {
                    function2.invoke(Boolean.valueOf(!z4));
                    function1.invoke(Boolean.valueOf(!z4));
                }
                return Unit.a;
            case 3:
                lag lagVar = (lag) obj3;
                k930 k930Var = (k930) ((xh) this.l).c;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i) {
                    String str9 = lagVar.a;
                    c9j c9jVar = (c9j) k930Var.d;
                    if (str9 == null) {
                        str9 = "";
                    }
                    c9jVar.t("user_id", str9);
                }
                if (this.k) {
                    String str10 = lagVar.b;
                    ((c9j) k930Var.d).t("device_id", str10 != null ? str10 : "");
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    hb1 hb1Var = ((a0h) this.l).q;
                    f = this.k ? 0.0f : 1.0f;
                    this.i = true;
                    if (hb1.b(hb1Var, new Float(f), (te1) obj3, null, this, 12) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Function1 function3 = (Function1) this.l;
                boolean z7 = this.i;
                function3.invoke(Boolean.valueOf(z7));
                if (z7 && this.k) {
                    ((uhl) obj3).setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 6:
                uhl uhlVar = (uhl) obj3;
                ks ksVar = (ks) this.l;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    if (this.k) {
                        uhlVar.setValue(Boolean.TRUE);
                        if (ksVar.k() == f7w.Hidden) {
                            ksVar.b(f7w.Collapsed);
                        }
                    } else if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        ksVar.b(f7w.Hidden);
                        cgu cguVarN0 = ut3.N0(new gr(ksVar, (byte) 8));
                        nm9 nm9Var = new nm9(2, null, (byte) 17);
                        this.i = true;
                        if (cn3.N(cguVarN0, nm9Var, this) == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                    return Unit.a;
                }
                if (!z8) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (z9) {
                    if (z9) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ti00 ti00Var = ((jpi) this.l).u;
                zh00 zh00Var = new zh00((ArrayList) obj3, oxe.ListWorker, this.k ? di00.c : ci00.c);
                this.i = true;
                Object objD = ti00Var.d(zh00Var, this);
                return objD == vo6Var8 ? vo6Var8 : objD;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    if (!this.k) {
                        return Unit.a;
                    }
                    tr trVar = new tr(ut3.N0(new sd1((e1i) obj3, (byte) 12)), (byte) 6);
                    this.i = true;
                    if (cn3.M(trVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function1) this.l).invoke(dzt.a);
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    m4w m4wVar = ((gxj) this.l).L;
                    xxj xxjVar = new xxj(this.k, (cf20) obj3);
                    this.i = true;
                    if (m4wVar.emit(xxjVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    g7 g7Var = ((gxj) this.l).i;
                    Point pointR = tsi.R((vie) obj3);
                    boolean z13 = this.k;
                    this.i = true;
                    g7Var.getClass();
                    Unit unitV = g7Var.v(new y34(new ManualCameraMode$Location(pointR, -1.0d, z13)));
                    if (unitV != vo6Var11) {
                        unitV = Unit.a;
                    }
                    if (unitV == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (z14) {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        hzg.W(obj);
                    }
                    return null;
                }
                hzg.W(obj);
                ack ackVar = (ack) this.l;
                e1s e1sVar = ackVar.j;
                n65 n65Var = new n65(this.k, ackVar, (ColorTheme) obj3);
                this.i = true;
                if (e1sVar.b.collect(n65Var, this) == vo6Var12) {
                    return vo6Var12;
                }
                lr6.f();
                return null;
            case 12:
                wdk wdkVar = (wdk) obj3;
                e6x e6xVar = wdkVar.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    e6xVar.m(null, a1o.d);
                    mr5 mr5Var2 = wdkVar.f;
                    k3l k3lVar = wdkVar.e;
                    this.l = mr5Var2;
                    this.i = true;
                    objB = k3lVar.B(this);
                    if (objB == vo6Var13) {
                        return vo6Var13;
                    }
                    mr5Var = mr5Var2;
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mr5Var = (mr5) this.l;
                    hzg.W(obj);
                    objB = obj;
                }
                sik sikVar = (sik) objB;
                mr5Var.getClass();
                sikVar.getClass();
                l1o l1oVar = sikVar.d;
                List list = sikVar.e;
                List list2 = sikVar.c;
                List list3 = sikVar.f;
                Instant instant3 = sikVar.a;
                LinkedHashSet linkedHashSetH = nuv.h(l1oVar.a.keySet(), l1oVar.b.keySet());
                List list4 = sikVar.b;
                List list5 = list4;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((pik) it.next()).a);
                    th = th;
                }
                Throwable th2 = th;
                Set setQ0 = CollectionsKt.Q0(arrayList3);
                List listA0 = CollectionsKt.A0(nuv.f(setQ0, linkedHashSetH));
                List listA1 = CollectionsKt.A0(nuv.f(linkedHashSetH, setQ0));
                List listB0 = CollectionsKt.B0(list5, new ne6((Object) new y0o((byte) 0), (byte) 19));
                ArrayList arrayList4 = new ArrayList(jz4.q(10, listB0));
                Iterator it2 = listB0.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    Iterator it3 = it2;
                    String str11 = "Tile store size";
                    List list6 = listA1;
                    String str12 = "Complete";
                    if (!zHasNext) {
                        e6x e6xVar2 = e6xVar;
                        sik sikVar2 = sikVar;
                        wdk wdkVar2 = wdkVar;
                        List list7 = list2;
                        List list8 = list3;
                        Instant instant4 = instant3;
                        List list9 = list4;
                        List list10 = list5;
                        List list11 = listA0;
                        ArrayList arrayList5 = arrayList4;
                        List listF0 = CollectionsKt.F0(50, arrayList5);
                        String str13 = jdk.a.format(instant4);
                        str13.getClass();
                        int size = list11.size();
                        int size2 = list6.size();
                        Iterator it4 = list10.iterator();
                        long j = 0;
                        while (it4.hasNext()) {
                            j += ((pik) it4.next()).c;
                        }
                        Iterator it5 = list10.iterator();
                        if (it5.hasNext()) {
                            lValueOf = Long.valueOf(((pik) it5.next()).c);
                            while (it5.hasNext()) {
                                Long lValueOf2 = Long.valueOf(((pik) it5.next()).c);
                                if (lValueOf.compareTo(lValueOf2) < 0) {
                                    lValueOf = lValueOf2;
                                }
                            }
                        } else {
                            lValueOf = th2;
                        }
                        long jLongValue = lValueOf != 0 ? lValueOf.longValue() : 0L;
                        double d = j / 30000.0d;
                        l9a l9aVar = d >= 1.0d ? l9a.Error : d >= 0.7d ? l9a.Caution : l9a.Normal;
                        List<pik> list12 = list10;
                        boolean z16 = list12 instanceof Collection;
                        if (z16 && list12.isEmpty()) {
                            i = 0;
                        } else {
                            i = 0;
                            for (pik pikVar : list12) {
                                List list13 = list12;
                                int i3 = size2;
                                long j2 = jLongValue;
                                boolean z17 = z16;
                                if (pikVar.c < pikVar.b && (i = i + 1) < 0) {
                                    iz4.o();
                                    throw th2;
                                }
                                z16 = z17;
                                size2 = i3;
                                list12 = list13;
                                jLongValue = j2;
                            }
                        }
                        List list14 = list12;
                        int i4 = size2;
                        long j3 = jLongValue;
                        boolean z18 = z16;
                        long j4 = 0;
                        for (Iterator it6 = list14.iterator(); it6.hasNext(); it6 = it6) {
                            j4 += ((pik) it6.next()).d;
                        }
                        long j5 = 0;
                        for (Iterator it7 = list7.iterator(); it7.hasNext(); it7 = it7) {
                            j5 += ((rik) it7.next()).e;
                        }
                        int i5 = (int) (100.0d * (1.0d - d));
                        if (z18 && list14.isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator it8 = list14.iterator();
                            i2 = 0;
                            while (it8.hasNext()) {
                                String str14 = ((pik) it8.next()).a;
                                str14.getClass();
                                hps hpsVarL = d8j.L(l1oVar, str14);
                                Object obj4 = hpsVarL.b;
                                if (obj4 == null && (obj4 = hpsVarL.c) == null) {
                                    k1o k1oVar = hpsVarL.d;
                                    obj4 = k1oVar != null ? k1oVar.b : th2;
                                    if (obj4 == null) {
                                        obj4 = k1oVar != null ? k1oVar.a : th2;
                                    }
                                }
                                if (obj4 != null && (i2 = i2 + 1) < 0) {
                                    iz4.o();
                                    throw th2;
                                }
                            }
                        }
                        int size3 = list9.size() - i2;
                        String str15 = jdk.a.format(instant4);
                        str15.getClass();
                        l9a l9aVar2 = l9a.Normal;
                        z4x z4xVar = new z4x("Snapshot taken", str15, l9aVar2);
                        String str16 = "Style packs";
                        long j6 = j4;
                        String str17 = "In DB, no Mapbox region";
                        List listJ2 = iz4.j(z4xVar, new z4x("Tile regions", String.valueOf(list9.size()), l9aVar2), new z4x("Style packs", String.valueOf(list7.size()), l9aVar2), new z4x("Region resources (SUM - upper bound)", jdk.a(j), l9aVar), new z4x("Largest single region (lower bound)", jdk.a(j3), l9aVar2), new z4x("Configured ceiling", jdk.a(30000L), l9aVar2), new z4x("Ceiling option key", "tile-region-max-tile-count", l9aVar2), new z4x("Headroom vs upper bound", jdk.a(30000 - j) + " (" + i5 + "%)", l9aVar), new z4x("Mapbox default ceiling (reference)", jdk.a(750L), l9aVar2), new z4x("Total region bytes (API)", jdk.d(j6), l9aVar2), new z4x("Total style pack bytes (API)", jdk.d(j5), l9aVar2), new z4x("Named regions", i2 + " of " + list9.size(), size3 > 0 ? l9a.Caution : l9aVar2), new z4x("Incomplete regions", String.valueOf(i), i > 0 ? l9a.Caution : l9aVar2), new z4x("In Mapbox, no DB row", String.valueOf(size), size > 0 ? l9a.Caution : l9aVar2), new z4x("In DB, no Mapbox region", String.valueOf(i4), i4 > 0 ? l9a.Caution : l9aVar2), new z4x("Load failures recorded", String.valueOf(list8.size()), list8.size() > 0 ? l9a.Error : l9aVar2), new z4x("Successful loads recorded", String.valueOf(sikVar2.g), l9aVar2));
                        long j7 = j6 + j5;
                        String str18 = "Mapbox storage on disk";
                        if (list.isEmpty()) {
                            listJ = a.c(new z4x("Mapbox storage on disk", "not measured", l9a.Caution));
                            arrayList = arrayList5;
                        } else {
                            List list15 = list;
                            Iterator it9 = list15.iterator();
                            long j8 = 0;
                            while (it9.hasNext()) {
                                j8 += ((qik) it9.next()).c;
                                j7 = j7;
                            }
                            long j9 = j7;
                            Iterator it10 = list15.iterator();
                            int i6 = 0;
                            while (it10.hasNext()) {
                                i6 += ((qik) it10.next()).d;
                            }
                            String strD = jdk.d(j8);
                            l9a l9aVar3 = l9a.Normal;
                            z4x z4xVar2 = new z4x("Mapbox storage on disk (total)", strD, l9aVar3);
                            z4x z4xVar3 = new z4x("Mapbox files on disk", jdk.a(i6), l9aVar3);
                            z4x z4xVar4 = new z4x("Accounted for by regions + style packs", jdk.d(j9), l9aVar3);
                            String strD2 = jdk.d(j8 - j9);
                            arrayList = arrayList5;
                            listJ = iz4.j(z4xVar2, z4xVar3, z4xVar4, new z4x("Unattributed on disk", strD2, l9aVar3));
                        }
                        tfg tfgVarC0 = isg.c0(CollectionsKt.s0(listJ2, listJ));
                        tfg tfgVarC1 = isg.c0(listF0);
                        int size4 = arrayList.size() - listF0.size();
                        int i7 = size4 < 0 ? 0 : size4;
                        List list16 = list7;
                        ArrayList arrayList6 = new ArrayList(jz4.q(10, list16));
                        Iterator it11 = list16.iterator();
                        while (it11.hasNext()) {
                            rik rikVar = (rik) it11.next();
                            rikVar.getClass();
                            String str19 = rikVar.a;
                            long j10 = rikVar.c;
                            String str20 = str18;
                            long j11 = rikVar.d;
                            Iterator it12 = it11;
                            String strK0 = StringsKt.k0('/', str19, str19);
                            String str21 = StringsKt.T(strK0) ? str19 : strK0;
                            String str22 = rikVar.a;
                            j89 j89VarM = zti.M(j11, j10);
                            String str23 = str17;
                            j89 j89Var2 = new j89(str12, jdk.b(j11, j10));
                            String str24 = str16;
                            String str25 = str12;
                            j89 j89Var3 = new j89(str11, jdk.d(rikVar.e));
                            Instant instant5 = rikVar.f;
                            if (instant5 == null || (str = jdk.a.format(instant5)) == null) {
                                str = "none";
                            }
                            arrayList6.add(new ua4(str21, str22, null, isg.c0(iz4.j(j89VarM, j89Var2, j89Var3, new j89("Expires", str), new j89("Glyphs", rikVar.b))), jdk.c(j11, j10)));
                            str18 = str20;
                            it11 = it12;
                            str17 = str23;
                            str12 = str25;
                            str16 = str24;
                            str11 = str11;
                        }
                        String str26 = str16;
                        String str27 = str17;
                        String str28 = str18;
                        tfg tfgVarC2 = isg.c0(arrayList6);
                        List<qik> list17 = list;
                        ArrayList arrayList7 = new ArrayList(jz4.q(10, list17));
                        for (qik qikVar : list17) {
                            qikVar.getClass();
                            String str29 = qikVar.a;
                            String str30 = qikVar.b;
                            long j12 = qikVar.c;
                            arrayList7.add(new ua4(str29, str30, null, isg.c0(iz4.j(new j89("Size on disk", jdk.d(j12)), new j89("Files", jdk.a(qikVar.d)))), j12 > 0 ? h8x.Complete : h8x.Empty));
                        }
                        tfg tfgVarC3 = isg.c0(arrayList7);
                        tfg tfgVarC4 = isg.c0(list11);
                        tfg tfgVarC5 = isg.c0(list6);
                        List<zsy> list18 = list8;
                        ArrayList arrayList8 = new ArrayList(jz4.q(10, list18));
                        for (zsy zsyVar : list18) {
                            arrayList8.add("[" + jdk.a.format(Instant.ofEpochMilli(zsyVar.d)) + "] " + zsyVar.b + " on " + zsyVar.a + ": " + zsyVar.c);
                        }
                        tfg tfgVarC6 = isg.c0(arrayList8);
                        tfg tfgVarC7 = isg.c0(sikVar2.h);
                        StringBuilder sbN = coi.n("=== AllTrails offline map data ===\nMapbox enforces its limit against a de-duplicated, store-wide Maps TILE count that no public API exposes. The SUM above counts RESOURCES per region and double-counts packs shared between regions, so it is an upper bound; the largest single region is a lower bound. The authoritative number appears only in TILE_COUNT_EXCEEDED error text.\n\n-- Summary --\n");
                        for (z4x z4xVar5 : tfgVarC0.b) {
                            sbN.append(z4xVar5.a + ": " + z4xVar5.b);
                            sbN.append('\n');
                        }
                        sbN.append('\n');
                        lwi.K("Tile regions", sbN, arrayList);
                        lwi.K(str26, sbN, tfgVarC2);
                        lwi.K(str28, sbN, tfgVarC3);
                        lwi.L(sbN, "In Mapbox, no DB row", tfgVarC4);
                        lwi.L(sbN, str27, tfgVarC5);
                        lwi.L(sbN, "Tile store load failures", tfgVarC6);
                        lwi.L(sbN, "Read errors", tfgVarC7);
                        String string = sbN.toString();
                        e6xVar2.m(th2, new a1o(false, new z0o(str13, tfgVarC0, "Mapbox enforces its limit against a de-duplicated, store-wide Maps TILE count that no public API exposes. The SUM above counts RESOURCES per region and double-counts packs shared between regions, so it is an upper bound; the largest single region is a lower bound. The authoritative number appears only in TILE_COUNT_EXCEEDED error text.", tfgVarC1, i7, tfgVarC2, tfgVarC3, tfgVarC4, tfgVarC5, tfgVarC6, tfgVarC7, string)));
                        if (this.k) {
                            wdkVar2.c.a(string);
                        }
                        return Unit.a;
                    }
                    pik pikVar2 = (pik) it3.next();
                    List list19 = list2;
                    boolean zContains = listA0.contains(pikVar2.a);
                    String str31 = pikVar2.a;
                    wdk wdkVar3 = wdkVar;
                    long j13 = pikVar2.b;
                    List list20 = list4;
                    List list21 = list5;
                    long j14 = pikVar2.c;
                    List list22 = list3;
                    hps hpsVarL2 = d8j.L(l1oVar, str31);
                    List list23 = listA0;
                    String str32 = hpsVarL2.c;
                    Object obj5 = hpsVarL2.b;
                    k1o k1oVar2 = hpsVarL2.d;
                    ogk ogkVar = hpsVarL2.a;
                    e6x e6xVar3 = e6xVar;
                    vei veiVarB2 = a.b();
                    sik sikVar3 = sikVar;
                    if (obj5 != null) {
                        str3 = "Area download (name from table_area)";
                    } else {
                        if (str32 != null) {
                            str3 = "Park download (slug from table_park)";
                        } else {
                            instant = instant3;
                            if ((k1oVar2 != null ? k1oVar2.b : th2) != null) {
                                str2 = "Trail map download (trail name from trail cache)";
                            } else if ((k1oVar2 != null ? k1oVar2.a : th2) != null) {
                                str2 = "Map download (name from map record)";
                            } else {
                                arrayList2 = arrayList4;
                                str2 = (ogkVar != null ? ogkVar.d : th2) == njk.Zoom0to16 ? "Park / area download (no name row found)" : ogkVar != null ? "Trail map download (map record not found)" : "Unrecognised region id";
                            }
                            arrayList2 = arrayList4;
                        }
                        veiVarB2.add(new j89("Source", str2));
                        veiVarB = a.b();
                        if (k1oVar2 == null && (str8 = k1oVar2.b) != null) {
                            veiVarB.add(new j89("Trail", str8));
                        }
                        if (k1oVar2 != null && (l2 = k1oVar2.c) != null) {
                            veiVarB.add(new j89("Trail id", String.valueOf(l2.longValue())));
                        }
                        if (k1oVar2 != null && (str7 = k1oVar2.a) != null) {
                            veiVarB.add(new j89("Map name", str7));
                        }
                        veiVarB2.addAll(a.a(veiVarB));
                        if (ogkVar == null) {
                            collectionJ = y9a.b;
                        } else {
                            njk njkVar = ogkVar.d;
                            IntRange intRangeM574toMapboxZoomRange5Fy4A = njkVar.m574toMapboxZoomRange5Fy4A();
                            collectionJ = iz4.j(new j89("Resolution", njkVar + " (z" + intRangeM574toMapboxZoomRange5Fy4A.b + "-" + intRangeM574toMapboxZoomRange5Fy4A.c + ")"), new j89("Layer", ogkVar.c), new j89("Map local id", String.valueOf(ogkVar.a)), new j89("Download id", String.valueOf(ogkVar.b)));
                        }
                        veiVarB2.addAll(collectionJ);
                        j89 j89VarM2 = zti.M(j14, j13);
                        j89 j89Var4 = new j89("Complete", jdk.b(j14, j13));
                        j89 j89Var5 = new j89("Tile store size", jdk.d(pikVar2.d));
                        instant2 = pikVar2.e;
                        if (instant2 != null || (str4 = jdk.a.format(instant2)) == null) {
                            str4 = "none";
                        }
                        veiVarB2.addAll(iz4.j(j89VarM2, j89Var4, j89Var5, new j89("Expires", str4)));
                        oikVar = (oik) l1oVar.a.get(str31);
                        if (oikVar == null) {
                            j89Var = new j89("AllTrails DB bundle", "no row — storage still counts toward the ceiling", l9a.Caution);
                        } else {
                            sb = new StringBuilder();
                            sb.append(oikVar.a);
                            sb.append(" at ");
                            sb.append(((int) (oikVar.b * 100.0f)) + "%");
                            l = oikVar.c;
                            if (l != null) {
                                long jLongValue2 = l.longValue();
                                sb.append(", ");
                                sb.append(jdk.d(jLongValue2));
                            }
                            j89Var = new j89("AllTrails DB bundle", sb.toString());
                        }
                        veiVarB2.add(j89Var);
                        vei veiVarA = a.a(veiVarB2);
                        if (obj5 == null) {
                            if (str32 == null) {
                                if (k1oVar2 != 0) {
                                    obj2 = k1oVar2.b;
                                } else {
                                    obj2 = th2;
                                }
                                if (obj2 == null) {
                                    obj5 = obj2;
                                } else if (k1oVar2 != null) {
                                    obj5 = k1oVar2.a;
                                } else {
                                    obj5 = th2;
                                }
                            } else {
                                obj5 = str32;
                            }
                        }
                        if (obj5 == null) {
                            if (ogkVar != null) {
                                objI = d6e.i(ogkVar.a, "Map ");
                            } else {
                                objI = th2;
                            }
                            if (objI == null) {
                                str5 = str31;
                            } else {
                                str5 = objI;
                            }
                        } else {
                            str5 = obj5;
                        }
                        String str33 = pikVar2.a;
                        if (zContains) {
                            str6 = "NO DB ROW";
                        } else {
                            str6 = th2;
                        }
                        ua4 ua4Var = new ua4(str5, str33, str6, isg.c0(veiVarA), jdk.c(j14, j13));
                        ArrayList arrayList9 = arrayList2;
                        arrayList9.add(ua4Var);
                        arrayList4 = arrayList9;
                        it2 = it3;
                        listA1 = list6;
                        list2 = list19;
                        wdkVar = wdkVar3;
                        list4 = list20;
                        list5 = list21;
                        list3 = list22;
                        listA0 = list23;
                        e6xVar = e6xVar3;
                        sikVar = sikVar3;
                        instant3 = instant;
                    }
                    String str34 = str3;
                    instant = instant3;
                    str2 = str34;
                    arrayList2 = arrayList4;
                    veiVarB2.add(new j89("Source", str2));
                    veiVarB = a.b();
                    if (k1oVar2 == null) {
                    }
                    if (k1oVar2 != null) {
                        veiVarB.add(new j89("Trail id", String.valueOf(l2.longValue())));
                    }
                    if (k1oVar2 != null) {
                        veiVarB.add(new j89("Map name", str7));
                    }
                    veiVarB2.addAll(a.a(veiVarB));
                    if (ogkVar == null) {
                        collectionJ = y9a.b;
                    } else {
                        njk njkVar2 = ogkVar.d;
                        IntRange intRangeM574toMapboxZoomRange5Fy4A2 = njkVar2.m574toMapboxZoomRange5Fy4A();
                        collectionJ = iz4.j(new j89("Resolution", njkVar2 + " (z" + intRangeM574toMapboxZoomRange5Fy4A2.b + "-" + intRangeM574toMapboxZoomRange5Fy4A2.c + ")"), new j89("Layer", ogkVar.c), new j89("Map local id", String.valueOf(ogkVar.a)), new j89("Download id", String.valueOf(ogkVar.b)));
                    }
                    veiVarB2.addAll(collectionJ);
                    j89 j89VarM3 = zti.M(j14, j13);
                    j89 j89Var6 = new j89("Complete", jdk.b(j14, j13));
                    j89 j89Var7 = new j89("Tile store size", jdk.d(pikVar2.d));
                    instant2 = pikVar2.e;
                    if (instant2 != null) {
                        str4 = "none";
                    } else {
                        str4 = "none";
                    }
                    veiVarB2.addAll(iz4.j(j89VarM3, j89Var6, j89Var7, new j89("Expires", str4)));
                    oikVar = (oik) l1oVar.a.get(str31);
                    if (oikVar == null) {
                        j89Var = new j89("AllTrails DB bundle", "no row — storage still counts toward the ceiling", l9a.Caution);
                    } else {
                        sb = new StringBuilder();
                        sb.append(oikVar.a);
                        sb.append(" at ");
                        sb.append(((int) (oikVar.b * 100.0f)) + "%");
                        l = oikVar.c;
                        if (l != null) {
                            long jLongValue3 = l.longValue();
                            sb.append(", ");
                            sb.append(jdk.d(jLongValue3));
                        }
                        j89Var = new j89("AllTrails DB bundle", sb.toString());
                    }
                    veiVarB2.add(j89Var);
                    vei veiVarA2 = a.a(veiVarB2);
                    if (obj5 == null) {
                        if (str32 == null) {
                            if (k1oVar2 != 0) {
                                obj2 = k1oVar2.b;
                            } else {
                                obj2 = th2;
                            }
                            if (obj2 == null) {
                                obj5 = obj2;
                            } else if (k1oVar2 != null) {
                                obj5 = k1oVar2.a;
                            } else {
                                obj5 = th2;
                            }
                        } else {
                            obj5 = str32;
                        }
                    }
                    if (obj5 == null) {
                        if (ogkVar != null) {
                            objI = d6e.i(ogkVar.a, "Map ");
                        } else {
                            objI = th2;
                        }
                        if (objI == null) {
                            str5 = str31;
                        } else {
                            str5 = objI;
                        }
                    } else {
                        str5 = obj5;
                    }
                    String str35 = pikVar2.a;
                    if (zContains) {
                        str6 = "NO DB ROW";
                    } else {
                        str6 = th2;
                    }
                    ua4 ua4Var2 = new ua4(str5, str35, str6, isg.c0(veiVarA2), jdk.c(j14, j13));
                    ArrayList arrayList10 = arrayList2;
                    arrayList10.add(ua4Var2);
                    arrayList4 = arrayList10;
                    it2 = it3;
                    listA1 = list6;
                    list2 = list19;
                    wdkVar = wdkVar3;
                    list4 = list20;
                    list5 = list21;
                    list3 = list22;
                    listA0 = list23;
                    e6xVar = e6xVar3;
                    sikVar = sikVar3;
                    instant3 = instant;
                }
                break;
            case 13:
                return b(obj);
            case 14:
                boolean z19 = this.k;
                ocn ocnVar = (ocn) obj3;
                dcn dcnVar = (dcn) this.l;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    kf10 kf10Var = dcnVar.g;
                    mcn mcnVar = new mcn(ocnVar, z19);
                    this.i = true;
                    if (kf10Var.b(mcnVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                hz0 hz0Var = dcnVar.h;
                sn0 sn0Var = sn0.Push;
                switch (pcn.a[ocnVar.ordinal()]) {
                    case 1:
                        un0Var = un0.SocialGraph;
                        break;
                    case 2:
                        un0Var = un0.Likes;
                        break;
                    case 3:
                        un0Var = un0.Comments;
                        break;
                    case 4:
                        un0Var = un0.OffRouteAlerts;
                        break;
                    case 5:
                        un0Var = un0.LifelineReminders;
                        break;
                    case 6:
                        un0Var = un0.AlltrailsPromos;
                        break;
                    case 7:
                        un0Var = un0.AlltrailsFeatures;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                hz0Var.b(new zan(z19, sn0Var, un0Var));
                return Unit.a;
            case 15:
                boolean z21 = this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    if (z21) {
                        this.k = z21;
                        this.i = true;
                        int i8 = yko.d;
                        if (((yko) this.l).a((lad) obj3, this) == vo6Var15) {
                            return vo6Var15;
                        }
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    if (this.k) {
                        this.i = true;
                        if (cn1.I(1000L, this) == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                    return Unit.a;
                }
                if (!z23) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((vi7) this.l).invoke(Boolean.TRUE);
                ((Function0) obj3).invoke();
                return Unit.a;
            case 17:
                boolean z24 = this.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vie vieVar = ((ilq) this.l).g;
                double d2 = vieVar.b;
                double d3 = vieVar.c;
                n3l n3lVar = vieVar.d;
                j8j j8jVar = new j8j(d2, d3, n3lVar != null ? n3lVar.a : 0.0d);
                boolean z25 = this.i;
                pcz pczVar = ((rmq) obj3).b;
                if (z25) {
                    rj00 rj00Var = pczVar.p0;
                    if (rj00Var != null) {
                        dValueOf = Double.valueOf(rj00Var.g(j8jVar, z24));
                    } else {
                        dValueOf = null;
                    }
                } else {
                    rj00 rj00Var2 = pczVar.p0;
                    if (rj00Var2 != null) {
                        ArrayList arrayList11 = rj00Var2.b.a;
                        if (z24) {
                            rj00Var2.e();
                            y620 y620Var = rj00Var2.e;
                            if (y620Var != null) {
                                oigVar = y620Var.f;
                            } else {
                                qbv qbvVar = (qbv) CollectionsKt.firstOrNull(arrayList11);
                                if (qbvVar != null) {
                                    oigVar = qbvVar.a;
                                } else {
                                    oigVar = null;
                                }
                            }
                        } else {
                            qbv qbvVar2 = (qbv) CollectionsKt.firstOrNull(arrayList11);
                            if (qbvVar2 != null) {
                                oigVar = qbvVar2.a;
                            } else {
                                oigVar = null;
                            }
                        }
                        if (oigVar != null) {
                            dValueOf = Double.valueOf(oigVar.b.c().v(j8jVar.c()).m());
                        } else {
                            dValueOf = null;
                        }
                    } else {
                        dValueOf = null;
                    }
                }
                if (dValueOf != null) {
                    return new n3l(dValueOf.doubleValue());
                }
                return null;
            case 18:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    zt9 zt9Var = (zt9) this.l;
                    lgl lglVar = (lgl) (this.k ? zt9Var.c : zt9Var.d);
                    this.i = true;
                    if (lglVar.a((ar9) obj3, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    hb1 hb1Var2 = (hb1) this.l;
                    f = this.k ? 1.0f : 0.8f;
                    this.i = true;
                    if (hb1.b(hb1Var2, new Float(f), (j210) obj3, null, this, 12) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(yko ykoVar, lad ladVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 15;
        this.l = ykoVar;
        this.j = ladVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(wdk wdkVar, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wdkVar;
        this.k = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(Object obj, Serializable serializable, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = serializable;
        this.k = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(Object obj, boolean z, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.k = z;
        this.j = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(Function1 function1, boolean z, boolean z2, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 5;
        this.l = function1;
        this.i = z;
        this.k = z2;
        this.j = uhlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(boolean z, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = z;
        this.l = obj;
        this.j = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q93(boolean z, Object obj, Object obj2, boolean z2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.l = obj;
        this.j = obj2;
        this.k = z2;
    }
}
