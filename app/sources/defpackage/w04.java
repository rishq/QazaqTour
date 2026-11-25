package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import androidx.constraintlayout.core.parser.CLParsingException;
import com.userleap.EventPayload;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w04 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w04(Object obj, Object obj2, Object obj3, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    private final Object b() {
        d74 d74Var = (d74) this.i;
        ect ectVar = gct.c;
        tg30 tg30Var = (tg30) this.j;
        View view = (View) this.k;
        int i = tg30.y;
        Bitmap bitmap = null;
        try {
            Object objM = lwi.M(view);
            Throwable thB = gct.b(objM);
            if (thB == null) {
                Bitmap bitmap2 = (Bitmap) objM;
                dl30.f(tg30Var.u, "Privacy-safe view bitmap captured with redaction", "Size: " + bitmap2.getWidth() + "x" + bitmap2.getHeight(), 60);
                bitmap = bitmap2;
            } else {
                dl30.i(tg30Var.u, "Failed to create privacy-safe bitmap from view", null, "View: " + view.getClass().getSimpleName() + ", Size: " + view.getWidth() + "x" + view.getHeight() + ", Error: " + thB.getMessage(), lza.b(thB), 50);
            }
        } catch (Exception e) {
            dl30.i(tg30Var.u, "Exception in handler.post for captureViewBitmap", e.getMessage(), null, null, 60);
        }
        d74Var.resumeWith(bitmap);
        return Unit.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x0332 A[PHI: r29
  0x0332: PHI (r29v21 java.util.Iterator) = 
  (r29v7 java.util.Iterator)
  (r29v8 java.util.Iterator)
  (r29v9 java.util.Iterator)
  (r29v10 java.util.Iterator)
  (r29v11 java.util.Iterator)
  (r29v12 java.util.Iterator)
  (r29v13 java.util.Iterator)
  (r29v14 java.util.Iterator)
  (r29v15 java.util.Iterator)
  (r29v16 java.util.Iterator)
  (r29v17 java.util.Iterator)
  (r29v18 java.util.Iterator)
  (r29v19 java.util.Iterator)
  (r29v22 java.util.Iterator)
 binds: [B:205:0x03e9, B:201:0x03dc, B:197:0x03cf, B:193:0x03c2, B:189:0x03b5, B:185:0x03a8, B:181:0x039b, B:177:0x038b, B:173:0x037d, B:169:0x036d, B:165:0x035d, B:161:0x034d, B:157:0x033d, B:154:0x0330] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:244:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:246:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:250:0x0505  */
    /* JADX WARN: Code duplicated, block: B:252:0x0509  */
    /* JADX WARN: Code duplicated, block: B:256:0x051d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0521  */
    /* JADX WARN: Code duplicated, block: B:276:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:295:0x0637  */
    /* JADX WARN: Code duplicated, block: B:305:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:317:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:344:0x075f  */
    /* JADX WARN: Code duplicated, block: B:360:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:391:0x086c  */
    /* JADX WARN: Code duplicated, block: B:417:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:470:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:588:0x0c2f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:715:0x0e49  */
    /* JADX WARN: Code duplicated, block: B:809:0x10dc  */
    /* JADX WARN: Code duplicated, block: B:828:0x110e  */
    /* JADX WARN: Code duplicated, block: B:903:0x0544 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0235  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws CLParsingException {
        byte b;
        qs3 qs3Var;
        String str;
        mq50 mq50Var;
        byte b2;
        byte b3;
        qs3 qs3Var2;
        String strB;
        qs3 qs3Var3;
        String strB2;
        byte b4;
        byte b5;
        String str2;
        String str3;
        String strA;
        byte b6;
        float fL;
        float fV;
        float fV2;
        float fV3;
        String strF;
        int iL;
        mq50 mq50Var2;
        Iterator it;
        mq50 mq50Var3;
        Iterator it2;
        float fT;
        float fA;
        float f;
        float fA2;
        float fA3;
        float fT2;
        String strF2;
        Iterator it3;
        byte b7;
        mq50 mq50Var4;
        String strF3;
        String strZ;
        String strZ2;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        String strF4;
        String strZ3;
        String strZ4;
        float fL2;
        float f2;
        float fV4;
        float fV5;
        Float fValueOf4;
        Float f3;
        Float fValueOf5;
        mq50 mq50Var5;
        ks3 ks3Var;
        float fT3;
        float fA4;
        float fA5;
        HashMap map;
        HashMap map2;
        HashMap map3;
        byte b8 = this.h;
        v76 v76Var = null;
        byte b9 = 6;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        byte b10 = 2;
        byte b11 = 0;
        byte b12 = 1;
        switch (b8) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) obj3;
                animatorSet.addListener(((z04) obj2).y);
                Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) obj;
                if (animatorListener != null) {
                    animatorSet.addListener(animatorListener);
                }
                return Unit.a;
            case 1:
                List list = (List) obj3;
                n86 n86Var = (n86) obj2;
                int size = list.size();
                int i = 0;
                while (true) {
                    String str4 = "] : ";
                    if (i >= size) {
                        r5x r5xVar = (r5x) obj;
                        qs3 qs3Var4 = n86Var.b.a;
                        mq50 mq50Var6 = new mq50((byte) 12);
                        mq50Var6.c = new HashMap();
                        mq50Var6.d = new HashMap();
                        mq50Var6.e = new HashMap();
                        Iterator it4 = qs3Var4.D().iterator();
                        while (it4.hasNext()) {
                            String str5 = (String) it4.next();
                            ms3 ms3VarS = qs3Var4.s(str5);
                            str5.getClass();
                            switch (str5.hashCode()) {
                                case -1824489883:
                                    if (str5.equals("Helpers")) {
                                        b = b11;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                case 1875016085:
                                    if (str5.equals("Generate")) {
                                        b = b12;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                case 1921490263:
                                    if (str5.equals("Variables")) {
                                        b = b10;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                default:
                                    b = -1;
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    qs3Var = qs3Var4;
                                    it4 = it4;
                                    str = str4;
                                    mq50Var = mq50Var6;
                                    b2 = b10;
                                    if (ms3VarS instanceof ks3) {
                                        ks3 ks3Var2 = (ks3) ms3VarS;
                                        for (int i2 = 0; i2 < ks3Var2.f.size(); i2++) {
                                            ms3 ms3VarR = ks3Var2.r(i2);
                                            if (ms3VarR instanceof ks3) {
                                                ks3 ks3Var3 = (ks3) ms3VarR;
                                                if (ks3Var3.f.size() > 1) {
                                                    String strZ5 = ks3Var3.z(0);
                                                    switch (strZ5.hashCode()) {
                                                        case -1785507558:
                                                            if (strZ5.equals("vGuideline")) {
                                                                b3 = 0;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            break;
                                                        case -1252464839:
                                                            if (strZ5.equals("hChain")) {
                                                                b3 = 1;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            break;
                                                        case -851656725:
                                                            if (strZ5.equals("vChain")) {
                                                                b3 = b2;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            break;
                                                        case 965681512:
                                                            if (strZ5.equals("hGuideline")) {
                                                                b3 = 3;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            break;
                                                        default:
                                                            b3 = -1;
                                                            break;
                                                    }
                                                    switch (b3) {
                                                        case 0:
                                                            ms3 ms3VarR2 = ks3Var3.r(1);
                                                            if ((ms3VarR2 instanceof qs3) && (strB = (qs3Var2 = (qs3) ms3VarR2).B("id")) != null) {
                                                                z0v.J(1, r5xVar, strB, qs3Var2);
                                                            }
                                                            break;
                                                        case 1:
                                                            z0v.F(0, r5xVar, mq50Var, ks3Var3);
                                                            break;
                                                        case 2:
                                                            z0v.F(1, r5xVar, mq50Var, ks3Var3);
                                                            break;
                                                        case 3:
                                                            ms3 ms3VarR3 = ks3Var3.r(1);
                                                            if ((ms3VarR3 instanceof qs3) && (strB2 = (qs3Var3 = (qs3) ms3VarR3).B("id")) != null) {
                                                                z0v.J(0, r5xVar, strB2, qs3Var3);
                                                            }
                                                            break;
                                                        default:
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case 1:
                                    qs3Var = qs3Var4;
                                    it4 = it4;
                                    str = str4;
                                    mq50Var = mq50Var6;
                                    b2 = b10;
                                    if (ms3VarS instanceof qs3) {
                                        qs3 qs3Var5 = (qs3) ms3VarS;
                                        for (String str6 : qs3Var5.D()) {
                                            ms3 ms3VarS2 = qs3Var5.s(str6);
                                            HashMap map4 = (HashMap) mq50Var.e;
                                            ArrayList arrayList = map4.containsKey(str6) ? (ArrayList) map4.get(str6) : null;
                                            if (arrayList != null && (ms3VarS2 instanceof qs3)) {
                                                Iterator it5 = arrayList.iterator();
                                                while (it5.hasNext()) {
                                                    z0v.K(r5xVar, mq50Var, (String) it5.next(), (qs3) ms3VarS2);
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    qs3Var = qs3Var4;
                                    it4 = it4;
                                    String str7 = str4;
                                    mq50Var = mq50Var6;
                                    b2 = b10;
                                    if (ms3VarS instanceof qs3) {
                                        qs3 qs3Var6 = (qs3) ms3VarS;
                                        for (String str8 : qs3Var6.D()) {
                                            ms3 ms3VarS3 = qs3Var6.s(str8);
                                            if (ms3VarS3 instanceof os3) {
                                                ((HashMap) mq50Var.c).put(str8, Integer.valueOf(ms3VarS3.l()));
                                            } else {
                                                if (ms3VarS3 instanceof qs3) {
                                                    qs3 qs3Var7 = (qs3) ms3VarS3;
                                                    if (qs3Var7.C("from") && qs3Var7.C("to")) {
                                                        float fI = mq50Var.i(qs3Var7.s("from"));
                                                        float fI2 = mq50Var.i(qs3Var7.s("to"));
                                                        String strB3 = qs3Var7.B("prefix");
                                                        String strB4 = qs3Var7.B("postfix");
                                                        HashMap map5 = (HashMap) mq50Var.d;
                                                        if (map5.containsKey(str8)) {
                                                            map5.get(str8);
                                                        }
                                                        o86 o86Var = new o86();
                                                        o86Var.a = false;
                                                        o86Var.d = 0.0f;
                                                        if (strB3 == null) {
                                                            strB3 = "";
                                                        }
                                                        o86Var.b = strB3;
                                                        if (strB4 == null) {
                                                            strB4 = "";
                                                        }
                                                        o86Var.c = strB4;
                                                        o86Var.e = fI2;
                                                        map5.put(str8, o86Var);
                                                        HashMap map6 = (HashMap) mq50Var.e;
                                                        ArrayList arrayList2 = new ArrayList();
                                                        int i3 = (int) fI;
                                                        int i4 = (int) fI2;
                                                        int i5 = i3;
                                                        while (i3 <= i4) {
                                                            arrayList2.add(o86Var.b + i5 + o86Var.c);
                                                            i5++;
                                                            i3++;
                                                        }
                                                        map6.put(str8, arrayList2);
                                                    } else if (qs3Var7.C("from") && qs3Var7.C("step")) {
                                                        float fI3 = mq50Var.i(qs3Var7.s("from"));
                                                        float fI4 = mq50Var.i(qs3Var7.s("step"));
                                                        HashMap map7 = (HashMap) mq50Var.d;
                                                        if (map7.containsKey(str8)) {
                                                            map7.get(str8);
                                                        }
                                                        q86 q86Var = new q86();
                                                        q86Var.a = fI4;
                                                        q86Var.b = fI3;
                                                        map7.put(str8, q86Var);
                                                    } else if (qs3Var7.C("ids")) {
                                                        ms3 ms3VarS4 = qs3Var7.s("ids");
                                                        if (!(ms3VarS4 instanceof ks3)) {
                                                            throw new CLParsingException("no array found for key <ids>, found [" + ms3VarS4.n() + str7 + ms3VarS4, qs3Var7);
                                                        }
                                                        ks3 ks3Var4 = (ks3) ms3VarS4;
                                                        ArrayList arrayList3 = new ArrayList();
                                                        for (int i6 = 0; i6 < ks3Var4.f.size(); i6++) {
                                                            arrayList3.add(ks3Var4.z(i6));
                                                        }
                                                        ((HashMap) mq50Var.e).put(str8, arrayList3);
                                                    } else {
                                                        str2 = str7;
                                                        if (qs3Var7.C("tag")) {
                                                            String strA2 = qs3Var7.A("tag");
                                                            HashMap map8 = r5xVar.e;
                                                            ((HashMap) mq50Var.e).put(str8, map8.containsKey(strA2) ? (ArrayList) map8.get(strA2) : null);
                                                        }
                                                    }
                                                    str2 = str7;
                                                }
                                                str7 = str2;
                                            }
                                            str2 = str7;
                                            str7 = str2;
                                        }
                                    }
                                    str = str7;
                                    break;
                                default:
                                    if (ms3VarS instanceof qs3) {
                                        qs3 qs3Var8 = (qs3) ms3VarS;
                                        Iterator it6 = qs3Var8.D().iterator();
                                        while (true) {
                                            if (!it6.hasNext()) {
                                                strA = null;
                                            } else if (((String) it6.next()).equals(LinkHeader.Parameters.Type)) {
                                                strA = qs3Var8.A(LinkHeader.Parameters.Type);
                                            }
                                        }
                                        if (strA != null) {
                                            switch (strA) {
                                                case "vGuideline":
                                                    b6 = b11;
                                                    break;
                                                case "column":
                                                    b6 = b12;
                                                    break;
                                                case "hChain":
                                                    b6 = b10;
                                                    break;
                                                case "vChain":
                                                    b6 = 3;
                                                    break;
                                                case "barrier":
                                                    b6 = 4;
                                                    break;
                                                case "row":
                                                    b6 = 5;
                                                    break;
                                                case "grid":
                                                    b6 = b9;
                                                    break;
                                                case "hFlow":
                                                    b6 = 7;
                                                    break;
                                                case "vFlow":
                                                    b6 = 8;
                                                    break;
                                                case "hGuideline":
                                                    b6 = 9;
                                                    break;
                                                default:
                                                    b6 = -1;
                                                    break;
                                            }
                                            String str9 = "\"";
                                            qs3Var = qs3Var4;
                                            switch (b6) {
                                                case 0:
                                                    it4 = it4;
                                                    str3 = str4;
                                                    b2 = 2;
                                                    mq50Var = mq50Var6;
                                                    z0v.J(1, r5xVar, str5, qs3Var8);
                                                    break;
                                                case 1:
                                                case 5:
                                                case 6:
                                                    it4 = it4;
                                                    str3 = str4;
                                                    mq50Var = mq50Var6;
                                                    e86 e86VarB = r5xVar.b(str5);
                                                    l7c l7cVar = e86VarB.c;
                                                    if (l7cVar == null || !(l7cVar instanceof g6f)) {
                                                        p5x p5xVar = p5x.GRID;
                                                        if (strA.charAt(0) == 'r') {
                                                            p5xVar = p5x.ROW;
                                                        } else if (strA.charAt(0) == 'c') {
                                                            p5xVar = p5x.COLUMN;
                                                        }
                                                        g6f g6fVar = new g6f(r5xVar, p5xVar);
                                                        e86VarB.c = g6fVar;
                                                        e86VarB.b(g6fVar.a());
                                                    }
                                                    g6f g6fVar2 = (g6f) e86VarB.c;
                                                    for (String str10 : qs3Var8.D()) {
                                                        str10.getClass();
                                                        switch (str10) {
                                                            case "orientation":
                                                                g6fVar2.r0 = qs3Var8.s(str10).l();
                                                                break;
                                                            case "padding":
                                                                ms3 ms3VarS5 = qs3Var8.s(str10);
                                                                if (ms3VarS5 instanceof ks3) {
                                                                    ks3 ks3Var5 = (ks3) ms3VarS5;
                                                                    if (ks3Var5.f.size() > 1) {
                                                                        fL = ks3Var5.v(0);
                                                                        fV3 = ks3Var5.v(1);
                                                                        if (ks3Var5.f.size() > 2) {
                                                                            fV2 = ks3Var5.v(2);
                                                                            try {
                                                                                try {
                                                                                    fV = ((ks3) ms3VarS5).v(3);
                                                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                                                    fV = 0.0f;
                                                                                }
                                                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                                            }
                                                                        } else {
                                                                            fV2 = fL;
                                                                            fV = fV3;
                                                                        }
                                                                    } else {
                                                                        fL = ms3VarS5.l();
                                                                        fV = fL;
                                                                        fV2 = fV;
                                                                        fV3 = fV2;
                                                                    }
                                                                } else {
                                                                    fL = ms3VarS5.l();
                                                                    fV = fL;
                                                                    fV2 = fV;
                                                                    fV3 = fV2;
                                                                }
                                                                g6fVar2.o0 = Math.round(r5xVar.a.a(fL));
                                                                g6fVar2.p0 = Math.round(r5xVar.a.a(fV3));
                                                                Math.round(r5xVar.a.a(fV2));
                                                                g6fVar2.q0 = Math.round(r5xVar.a.a(fV));
                                                                break;
                                                            case "contains":
                                                                ms3 ms3VarY = qs3Var8.y(str10);
                                                                ks3 ks3Var6 = ms3VarY instanceof ks3 ? (ks3) ms3VarY : null;
                                                                if (ks3Var6 != null) {
                                                                    for (int i7 = 0; i7 < ks3Var6.f.size(); i7++) {
                                                                        g6fVar2.q(r5xVar.b(ks3Var6.r(i7).f()));
                                                                    }
                                                                }
                                                                break;
                                                            case "hGap":
                                                                g6fVar2.u0 = r5xVar.a.a(qs3Var8.s(str10).k());
                                                                break;
                                                            case "rows":
                                                                int iL2 = qs3Var8.s(str10).l();
                                                                if (iL2 > 0 && g6fVar2.l0 != p5x.COLUMN) {
                                                                    g6fVar2.s0 = iL2;
                                                                }
                                                                break;
                                                            case "vGap":
                                                                g6fVar2.v0 = r5xVar.a.a(qs3Var8.s(str10).k());
                                                                break;
                                                            case "flags":
                                                                try {
                                                                    ms3 ms3VarS6 = qs3Var8.s(str10);
                                                                    if (ms3VarS6 instanceof os3) {
                                                                        iL = ms3VarS6.l();
                                                                        strF = "";
                                                                    } else {
                                                                        strF = ms3VarS6.f();
                                                                        iL = 0;
                                                                    }
                                                                } catch (Exception e) {
                                                                    System.err.println("Error parsing grid flags " + e);
                                                                    strF = "";
                                                                }
                                                                if (strF.isEmpty()) {
                                                                    g6fVar2.A0 = iL;
                                                                } else {
                                                                    g6fVar2.getClass();
                                                                    if (!strF.isEmpty()) {
                                                                        String[] strArrSplit = strF.split("\\|");
                                                                        g6fVar2.A0 = 0;
                                                                        for (String str11 : strArrSplit) {
                                                                            String lowerCase = str11.toLowerCase();
                                                                            lowerCase.getClass();
                                                                            if (lowerCase.equals("subgridbycolrow")) {
                                                                                g6fVar2.A0 |= 1;
                                                                            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                                                                                g6fVar2.A0 |= 2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            case "skips":
                                                                String strF5 = qs3Var8.s(str10).f();
                                                                if (strF5.contains(ServerSentEventKt.COLON)) {
                                                                    g6fVar2.z0 = strF5;
                                                                }
                                                                break;
                                                            case "spans":
                                                                String strF6 = qs3Var8.s(str10).f();
                                                                if (strF6.contains(ServerSentEventKt.COLON)) {
                                                                    g6fVar2.y0 = strF6;
                                                                }
                                                                break;
                                                            case "rowWeights":
                                                                String strF7 = qs3Var8.s(str10).f();
                                                                if (strF7.contains(",")) {
                                                                    g6fVar2.w0 = strF7;
                                                                }
                                                                break;
                                                            case "columns":
                                                                int iL3 = qs3Var8.s(str10).l();
                                                                if (iL3 > 0 && g6fVar2.l0 != p5x.ROW) {
                                                                    g6fVar2.t0 = iL3;
                                                                }
                                                                break;
                                                            case "columnWeights":
                                                                String strF8 = qs3Var8.s(str10).f();
                                                                if (strF8.contains(",")) {
                                                                    g6fVar2.x0 = strF8;
                                                                }
                                                                break;
                                                            default:
                                                                z0v.u(qs3Var8, r5xVar.b(str5), r5xVar, str10, mq50Var);
                                                                break;
                                                        }
                                                    }
                                                    b2 = 2;
                                                    break;
                                                case 2:
                                                case 3:
                                                    mq50Var2 = mq50Var6;
                                                    it4 = it4;
                                                    String str12 = "\"";
                                                    str3 = str4;
                                                    bd4 bd4Var = strA.charAt(0) == 'h' ? (k0g) r5xVar.e(p5x.HORIZONTAL_CHAIN) : (yf20) r5xVar.e(p5x.VERTICAL_CHAIN);
                                                    bd4Var.a = str5;
                                                    Iterator it7 = qs3Var8.D().iterator();
                                                    while (it7.hasNext()) {
                                                        String str13 = (String) it7.next();
                                                        str13.getClass();
                                                        switch (str13) {
                                                            case "bottom":
                                                            case "end":
                                                            case "top":
                                                            case "left":
                                                            case "right":
                                                            case "start":
                                                                it = it7;
                                                                mq50Var3 = mq50Var2;
                                                                z0v.G(qs3Var8, bd4Var, r5xVar, str13, mq50Var3);
                                                                str12 = str12;
                                                                mq50Var2 = mq50Var3;
                                                                it7 = it;
                                                                break;
                                                            case "contains":
                                                                ms3 ms3VarS7 = qs3Var8.s(str13);
                                                                if (ms3VarS7 instanceof ks3) {
                                                                    ks3 ks3Var7 = (ks3) ms3VarS7;
                                                                    if (ks3Var7.f.size() >= 1) {
                                                                        int i8 = 0;
                                                                        while (i8 < ks3Var7.f.size()) {
                                                                            ms3 ms3VarR4 = ks3Var7.r(i8);
                                                                            if (ms3VarR4 instanceof ks3) {
                                                                                ks3 ks3Var8 = (ks3) ms3VarR4;
                                                                                if (ks3Var8.f.size() > 0) {
                                                                                    String strF9 = ks3Var8.r(0).f();
                                                                                    int size2 = ks3Var8.f.size();
                                                                                    it2 = it7;
                                                                                    if (size2 != 2) {
                                                                                        if (size2 == 3) {
                                                                                            fT2 = ks3Var8.t(1);
                                                                                            fA = r5xVar.a.a(ks3Var8.t(2));
                                                                                            fA3 = fA;
                                                                                        } else if (size2 == 4) {
                                                                                            fT2 = ks3Var8.t(1);
                                                                                            float fA6 = r5xVar.a.a(ks3Var8.t(2));
                                                                                            fA = r5xVar.a.a(ks3Var8.t(3));
                                                                                            fA3 = fA6;
                                                                                        } else if (size2 != 6) {
                                                                                            fA = Float.NaN;
                                                                                            f = Float.NaN;
                                                                                            fA2 = Float.NaN;
                                                                                            fT = Float.NaN;
                                                                                            fA3 = Float.NaN;
                                                                                        } else {
                                                                                            float fT4 = ks3Var8.t(1);
                                                                                            fA3 = r5xVar.a.a(ks3Var8.t(2));
                                                                                            float fA7 = r5xVar.a.a(ks3Var8.t(3));
                                                                                            float fA8 = r5xVar.a.a(ks3Var8.t(4));
                                                                                            fA2 = r5xVar.a.a(ks3Var8.t(5));
                                                                                            fA = fA7;
                                                                                            fT = fT4;
                                                                                            f = fA8;
                                                                                        }
                                                                                        fT = fT2;
                                                                                        f = Float.NaN;
                                                                                        fA2 = Float.NaN;
                                                                                    } else {
                                                                                        fT = ks3Var8.t(1);
                                                                                        fA = Float.NaN;
                                                                                        f = Float.NaN;
                                                                                        fA2 = Float.NaN;
                                                                                        fA3 = Float.NaN;
                                                                                    }
                                                                                    bd4Var.q(strF9);
                                                                                    String string = strF9.toString();
                                                                                    if (!Float.isNaN(fT)) {
                                                                                        bd4Var.o0.put(string, Float.valueOf(fT));
                                                                                    }
                                                                                    if (!Float.isNaN(fA3)) {
                                                                                        bd4Var.p0.put(string, Float.valueOf(fA3));
                                                                                    }
                                                                                    if (!Float.isNaN(fA)) {
                                                                                        bd4Var.q0.put(string, Float.valueOf(fA));
                                                                                    }
                                                                                    if (!Float.isNaN(f)) {
                                                                                        HashMap map9 = bd4Var.r0;
                                                                                        if (map9 == null) {
                                                                                            map9 = new HashMap();
                                                                                            bd4Var.r0 = map9;
                                                                                        }
                                                                                        map9.put(string, Float.valueOf(f));
                                                                                    }
                                                                                    if (!Float.isNaN(fA2)) {
                                                                                        HashMap map10 = bd4Var.s0;
                                                                                        if (map10 == null) {
                                                                                            map10 = new HashMap();
                                                                                            bd4Var.s0 = map10;
                                                                                        }
                                                                                        map10.put(string, Float.valueOf(fA2));
                                                                                    }
                                                                                } else {
                                                                                    it2 = it7;
                                                                                    i8 = i8;
                                                                                }
                                                                            } else {
                                                                                it2 = it7;
                                                                                i8 = i8;
                                                                                bd4Var.q(ms3VarR4.f());
                                                                            }
                                                                            i8++;
                                                                            it7 = it2;
                                                                        }
                                                                        it = it7;
                                                                        mq50Var3 = mq50Var2;
                                                                        str12 = str12;
                                                                        mq50Var2 = mq50Var3;
                                                                        it7 = it;
                                                                        break;
                                                                    }
                                                                }
                                                                PrintStream printStream = System.err;
                                                                StringBuilder sbV = d6e.v(str5, " contains should be an array \"");
                                                                sbV.append(ms3VarS7.f());
                                                                sbV.append(str12);
                                                                printStream.println(sbV.toString());
                                                                break;
                                                            case "style":
                                                                ms3 ms3VarS8 = qs3Var8.s(str13);
                                                                if (ms3VarS8 instanceof ks3) {
                                                                    ks3 ks3Var9 = (ks3) ms3VarS8;
                                                                    if (ks3Var9.f.size() > 1) {
                                                                        strF2 = ks3Var9.z(0);
                                                                        bd4Var.n0 = ks3Var9.t(1);
                                                                    } else {
                                                                        strF2 = ms3VarS8.f();
                                                                    }
                                                                } else {
                                                                    strF2 = ms3VarS8.f();
                                                                }
                                                                if (strF2.equals("packed")) {
                                                                    bd4Var.t0 = m5x.PACKED;
                                                                } else if (strF2.equals("spread_inside")) {
                                                                    bd4Var.t0 = m5x.SPREAD_INSIDE;
                                                                } else {
                                                                    bd4Var.t0 = m5x.SPREAD;
                                                                }
                                                                it = it7;
                                                                mq50Var3 = mq50Var2;
                                                                str12 = str12;
                                                                mq50Var2 = mq50Var3;
                                                                it7 = it;
                                                                break;
                                                            default:
                                                                it = it7;
                                                                mq50Var3 = mq50Var2;
                                                                str12 = str12;
                                                                mq50Var2 = mq50Var3;
                                                                it7 = it;
                                                                break;
                                                        }
                                                        mq50Var = mq50Var2;
                                                        b2 = 2;
                                                    }
                                                    mq50Var = mq50Var2;
                                                    b2 = 2;
                                                    break;
                                                case 4:
                                                    mq50Var2 = mq50Var6;
                                                    it4 = it4;
                                                    str3 = str4;
                                                    boolean z = r5xVar.b;
                                                    o5x o5xVar = o5x.END;
                                                    e86 e86VarB2 = r5xVar.b(str5);
                                                    l7c l7cVar2 = e86VarB2.c;
                                                    if (l7cVar2 == null || !(l7cVar2 instanceof q13)) {
                                                        q13 q13Var = new q13(r5xVar);
                                                        q13Var.n0 = o5xVar;
                                                        e86VarB2.c = q13Var;
                                                        e86VarB2.b(q13Var.a());
                                                    }
                                                    q13 q13Var2 = (q13) e86VarB2.c;
                                                    for (String str14 : qs3Var8.D()) {
                                                        str14.getClass();
                                                        switch (str14) {
                                                            case "margin":
                                                                ms3 ms3VarY2 = qs3Var8.y(str14);
                                                                float fK = ms3VarY2 instanceof os3 ? ms3VarY2.k() : Float.NaN;
                                                                if (!Float.isNaN(fK)) {
                                                                    q13Var2.l(Float.valueOf(r5xVar.a.a(fK)));
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                                break;
                                                            case "direction":
                                                                switch (qs3Var8.A(str14)) {
                                                                    case "bottom":
                                                                        q13Var2.n0 = o5x.BOTTOM;
                                                                        break;
                                                                    case "end":
                                                                        if (!z) {
                                                                            q13Var2.n0 = o5x.LEFT;
                                                                            break;
                                                                        } else {
                                                                            q13Var2.n0 = o5x.RIGHT;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case "top":
                                                                        q13Var2.n0 = o5x.TOP;
                                                                        break;
                                                                    case "left":
                                                                        q13Var2.n0 = o5x.LEFT;
                                                                        break;
                                                                    case "right":
                                                                        q13Var2.n0 = o5x.RIGHT;
                                                                        break;
                                                                    case "start":
                                                                        if (!z) {
                                                                            q13Var2.n0 = o5x.RIGHT;
                                                                            break;
                                                                        } else {
                                                                            q13Var2.n0 = o5x.LEFT;
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                            case "contains":
                                                                ms3 ms3VarY3 = qs3Var8.y(str14);
                                                                ks3 ks3Var10 = ms3VarY3 instanceof ks3 ? (ks3) ms3VarY3 : null;
                                                                if (ks3Var10 == null) {
                                                                    break;
                                                                } else {
                                                                    for (int i9 = 0; i9 < ks3Var10.f.size(); i9++) {
                                                                        q13Var2.q(r5xVar.b(ks3Var10.r(i9).f()));
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    mq50Var = mq50Var2;
                                                    b2 = 2;
                                                    break;
                                                case 7:
                                                case 8:
                                                    Float fValueOf6 = Float.valueOf(0.5f);
                                                    boolean z2 = strA.charAt(0) == 'v';
                                                    e86 e86VarB3 = r5xVar.b(str5);
                                                    boolean z3 = z2;
                                                    l7c l7cVar3 = e86VarB3.c;
                                                    if (l7cVar3 == null || !(l7cVar3 instanceof yfd)) {
                                                        yfd yfdVar = z3 ? new yfd(r5xVar, p5x.VERTICAL_FLOW) : new yfd(r5xVar, p5x.HORIZONTAL_FLOW);
                                                        e86VarB3.c = yfdVar;
                                                        e86VarB3.b(yfdVar.a());
                                                    } else {
                                                        it4 = it4;
                                                    }
                                                    yfd yfdVar2 = (yfd) e86VarB3.c;
                                                    Iterator it8 = qs3Var8.D().iterator();
                                                    while (true) {
                                                        if (it8.hasNext()) {
                                                            String str15 = (String) it8.next();
                                                            str15.getClass();
                                                            switch (str15.hashCode()) {
                                                                case -1254185091:
                                                                    it3 = it8;
                                                                    if (str15.equals("hAlign")) {
                                                                        b7 = 0;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -1237307863:
                                                                    it3 = it8;
                                                                    if (str15.equals("hStyle")) {
                                                                        b7 = 1;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -1198076529:
                                                                    it3 = it8;
                                                                    if (str15.equals("hFlowBias")) {
                                                                        b7 = 2;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -853376977:
                                                                    it3 = it8;
                                                                    if (str15.equals("vAlign")) {
                                                                        b7 = 3;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -836499749:
                                                                    it3 = it8;
                                                                    if (str15.equals("vStyle")) {
                                                                        b7 = 4;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -806339567:
                                                                    it3 = it8;
                                                                    if (str15.equals("padding")) {
                                                                        b7 = 5;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -732635235:
                                                                    it3 = it8;
                                                                    if (str15.equals("vFlowBias")) {
                                                                        b7 = 6;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -567445985:
                                                                    it3 = it8;
                                                                    if (str15.equals("contains")) {
                                                                        b7 = 7;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case -488900360:
                                                                    it3 = it8;
                                                                    if (str15.equals("maxElement")) {
                                                                        b7 = 8;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case 3169614:
                                                                    it3 = it8;
                                                                    if (str15.equals("hGap")) {
                                                                        b7 = 9;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case 3575610:
                                                                    it3 = it8;
                                                                    if (str15.equals(LinkHeader.Parameters.Type)) {
                                                                        b7 = 10;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case 3586688:
                                                                    it3 = it8;
                                                                    if (str15.equals("vGap")) {
                                                                        b7 = 11;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                case 3657802:
                                                                    it3 = it8;
                                                                    if (str15.equals("wrap")) {
                                                                        b7 = 12;
                                                                    } else {
                                                                        b7 = -1;
                                                                    }
                                                                    break;
                                                                default:
                                                                    it3 = it8;
                                                                    b7 = -1;
                                                                    break;
                                                            }
                                                            switch (b7) {
                                                                case 0:
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    String strF10 = qs3Var8.s(str15).f();
                                                                    if (strF10.equals("end")) {
                                                                        yfdVar2.z0 = (byte) 1;
                                                                    } else if (strF10.equals("start")) {
                                                                        yfdVar2.z0 = (byte) 0;
                                                                    } else {
                                                                        yfdVar2.z0 = (byte) 2;
                                                                    }
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 1:
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    ms3 ms3VarS9 = qs3Var8.s(str15);
                                                                    if (ms3VarS9 instanceof ks3) {
                                                                        ks3 ks3Var11 = (ks3) ms3VarS9;
                                                                        if (ks3Var11.f.size() > 1) {
                                                                            strZ = ks3Var11.z(0);
                                                                            strF3 = ks3Var11.z(1);
                                                                            strZ2 = ks3Var11.f.size() > 2 ? ks3Var11.z(2) : "";
                                                                        } else {
                                                                            strF3 = ms3VarS9.f();
                                                                            strZ = "";
                                                                            strZ2 = strZ;
                                                                        }
                                                                    } else {
                                                                        strF3 = ms3VarS9.f();
                                                                        strZ = "";
                                                                        strZ2 = strZ;
                                                                    }
                                                                    if (!strF3.equals("")) {
                                                                        yfdVar2.v0 = m5x.getValueByString(strF3);
                                                                    }
                                                                    if (!strZ.equals("")) {
                                                                        yfdVar2.w0 = m5x.getValueByString(strZ);
                                                                    }
                                                                    if (!strZ2.equals("")) {
                                                                        yfdVar2.x0 = m5x.getValueByString(strZ2);
                                                                    }
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 2:
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    ms3 ms3VarS10 = qs3Var8.s(str15);
                                                                    if (ms3VarS10 instanceof ks3) {
                                                                        ks3 ks3Var12 = (ks3) ms3VarS10;
                                                                        if (ks3Var12.f.size() > 1) {
                                                                            fValueOf2 = Float.valueOf(ks3Var12.t(0));
                                                                            fValueOf = Float.valueOf(ks3Var12.t(1));
                                                                            fValueOf3 = ks3Var12.f.size() > 2 ? Float.valueOf(ks3Var12.t(2)) : fValueOf6;
                                                                        } else {
                                                                            fValueOf = Float.valueOf(ms3VarS10.k());
                                                                            fValueOf2 = fValueOf6;
                                                                            fValueOf3 = fValueOf2;
                                                                        }
                                                                    } else {
                                                                        fValueOf = Float.valueOf(ms3VarS10.k());
                                                                        fValueOf2 = fValueOf6;
                                                                        fValueOf3 = fValueOf2;
                                                                    }
                                                                    try {
                                                                        yfdVar2.h = fValueOf.floatValue();
                                                                        if (fValueOf2.floatValue() != 0.5f) {
                                                                            yfdVar2.K0 = fValueOf2.floatValue();
                                                                        }
                                                                        if (fValueOf3.floatValue() != 0.5f) {
                                                                            yfdVar2.L0 = fValueOf3.floatValue();
                                                                        }
                                                                    } catch (NumberFormatException unused3) {
                                                                    }
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 3:
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    switch (qs3Var8.s(str15).f()) {
                                                                        case "baseline":
                                                                            yfdVar2.y0 = (byte) 3;
                                                                            break;
                                                                        case "bottom":
                                                                            yfdVar2.y0 = (byte) 1;
                                                                            break;
                                                                        case "top":
                                                                            yfdVar2.y0 = (byte) 0;
                                                                            break;
                                                                        default:
                                                                            yfdVar2.y0 = (byte) 2;
                                                                            break;
                                                                    }
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 4:
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    ms3 ms3VarS11 = qs3Var8.s(str15);
                                                                    if (ms3VarS11 instanceof ks3) {
                                                                        ks3 ks3Var13 = (ks3) ms3VarS11;
                                                                        if (ks3Var13.f.size() > 1) {
                                                                            strZ3 = ks3Var13.z(0);
                                                                            strF4 = ks3Var13.z(1);
                                                                            strZ4 = ks3Var13.f.size() > 2 ? ks3Var13.z(2) : "";
                                                                        } else {
                                                                            strF4 = ms3VarS11.f();
                                                                            strZ3 = "";
                                                                            strZ4 = strZ3;
                                                                        }
                                                                    } else {
                                                                        strF4 = ms3VarS11.f();
                                                                        strZ3 = "";
                                                                        strZ4 = strZ3;
                                                                    }
                                                                    if (!strF4.equals("")) {
                                                                        yfdVar2.s0 = m5x.getValueByString(strF4);
                                                                    }
                                                                    if (!strZ3.equals("")) {
                                                                        yfdVar2.t0 = m5x.getValueByString(strZ3);
                                                                    }
                                                                    if (!strZ4.equals("")) {
                                                                        yfdVar2.u0 = m5x.getValueByString(strZ4);
                                                                    }
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 5:
                                                                    mq50Var4 = mq50Var6;
                                                                    str3 = str4;
                                                                    ms3 ms3VarS12 = qs3Var8.s(str15);
                                                                    if (ms3VarS12 instanceof ks3) {
                                                                        ks3 ks3Var14 = (ks3) ms3VarS12;
                                                                        if (ks3Var14.f.size() > 1) {
                                                                            float fV6 = ks3Var14.v(0);
                                                                            fV4 = ks3Var14.v(1);
                                                                            if (ks3Var14.f.size() > 2) {
                                                                                float fV7 = ks3Var14.v(2);
                                                                                try {
                                                                                    fV5 = ((ks3) ms3VarS12).v(3);
                                                                                    f2 = fV7;
                                                                                    fL2 = fV6;
                                                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                                                    f2 = fV7;
                                                                                    fL2 = fV6;
                                                                                    fV5 = 0.0f;
                                                                                }
                                                                            } else {
                                                                                fV5 = fV4;
                                                                                fL2 = fV6;
                                                                                f2 = fL2;
                                                                            }
                                                                        } else {
                                                                            fL2 = ms3VarS12.l();
                                                                            f2 = fL2;
                                                                            fV4 = f2;
                                                                            fV5 = fV4;
                                                                        }
                                                                    } else {
                                                                        fL2 = ms3VarS12.l();
                                                                        f2 = fL2;
                                                                        fV4 = f2;
                                                                        fV5 = fV4;
                                                                    }
                                                                    yfdVar2.C0 = Math.round(r5xVar.a.a(fL2));
                                                                    yfdVar2.E0 = Math.round(r5xVar.a.a(fV4));
                                                                    yfdVar2.D0 = Math.round(r5xVar.a.a(f2));
                                                                    yfdVar2.F0 = Math.round(r5xVar.a.a(fV5));
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 6:
                                                                    mq50Var4 = mq50Var6;
                                                                    str3 = str4;
                                                                    ms3 ms3VarS13 = qs3Var8.s(str15);
                                                                    if (ms3VarS13 instanceof ks3) {
                                                                        ks3 ks3Var15 = (ks3) ms3VarS13;
                                                                        if (ks3Var15.f.size() > 1) {
                                                                            Float fValueOf7 = Float.valueOf(ks3Var15.t(0));
                                                                            fValueOf4 = Float.valueOf(ks3Var15.t(1));
                                                                            fValueOf5 = ks3Var15.f.size() > 2 ? Float.valueOf(ks3Var15.t(2)) : fValueOf6;
                                                                            f3 = fValueOf7;
                                                                        } else {
                                                                            fValueOf4 = Float.valueOf(ms3VarS13.k());
                                                                            f3 = fValueOf6;
                                                                            fValueOf5 = f3;
                                                                        }
                                                                    } else {
                                                                        fValueOf4 = Float.valueOf(ms3VarS13.k());
                                                                        f3 = fValueOf6;
                                                                        fValueOf5 = f3;
                                                                    }
                                                                    try {
                                                                        yfdVar2.i = fValueOf4.floatValue();
                                                                        if (f3.floatValue() != 0.5f) {
                                                                            yfdVar2.I0 = f3.floatValue();
                                                                        }
                                                                        if (fValueOf5.floatValue() != 0.5f) {
                                                                            yfdVar2.J0 = fValueOf5.floatValue();
                                                                        }
                                                                    } catch (NumberFormatException unused5) {
                                                                    }
                                                                    str9 = str9;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 7:
                                                                    ms3 ms3VarS14 = qs3Var8.s(str15);
                                                                    if (ms3VarS14 instanceof ks3) {
                                                                        ks3 ks3Var16 = (ks3) ms3VarS14;
                                                                        str3 = str4;
                                                                        if (ks3Var16.f.size() >= 1) {
                                                                            int i10 = 0;
                                                                            while (i10 < ks3Var16.f.size()) {
                                                                                ms3 ms3VarR5 = ks3Var16.r(i10);
                                                                                int i11 = i10;
                                                                                if (ms3VarR5 instanceof ks3) {
                                                                                    ks3 ks3Var17 = (ks3) ms3VarR5;
                                                                                    if (ks3Var17.f.size() > 0) {
                                                                                        String strF11 = ks3Var17.r(0).f();
                                                                                        ks3Var = ks3Var16;
                                                                                        int size3 = ks3Var17.f.size();
                                                                                        mq50Var5 = mq50Var6;
                                                                                        if (size3 == 2) {
                                                                                            fT3 = ks3Var17.t(1);
                                                                                            fA4 = Float.NaN;
                                                                                        } else if (size3 != 3) {
                                                                                            if (size3 != 4) {
                                                                                                fT3 = Float.NaN;
                                                                                                fA4 = Float.NaN;
                                                                                            } else {
                                                                                                float fT5 = ks3Var17.t(1);
                                                                                                fA5 = r5xVar.a.a(ks3Var17.t(2));
                                                                                                fA4 = r5xVar.a.a(ks3Var17.t(3));
                                                                                                fT3 = fT5;
                                                                                            }
                                                                                            yfdVar2.q(strF11);
                                                                                            if (!Float.isNaN(fT3)) {
                                                                                                map3 = yfdVar2.o0;
                                                                                                if (map3 == null) {
                                                                                                    map3 = new HashMap();
                                                                                                    yfdVar2.o0 = map3;
                                                                                                }
                                                                                                map3.put(strF11, Float.valueOf(fT3));
                                                                                            }
                                                                                            if (!Float.isNaN(fA5)) {
                                                                                                map2 = yfdVar2.p0;
                                                                                                if (map2 == null) {
                                                                                                    map2 = new HashMap();
                                                                                                    yfdVar2.p0 = map2;
                                                                                                }
                                                                                                map2.put(strF11, Float.valueOf(fA5));
                                                                                            }
                                                                                            if (Float.isNaN(fA4)) {
                                                                                                map = yfdVar2.q0;
                                                                                                if (map == null) {
                                                                                                    map = new HashMap();
                                                                                                    yfdVar2.q0 = map;
                                                                                                }
                                                                                                map.put(strF11, Float.valueOf(fA4));
                                                                                            }
                                                                                        } else {
                                                                                            fT3 = ks3Var17.t(1);
                                                                                            fA4 = r5xVar.a.a(ks3Var17.t(2));
                                                                                        }
                                                                                        fA5 = fA4;
                                                                                        yfdVar2.q(strF11);
                                                                                        if (!Float.isNaN(fT3)) {
                                                                                            map3 = yfdVar2.o0;
                                                                                            if (map3 == null) {
                                                                                                map3 = new HashMap();
                                                                                                yfdVar2.o0 = map3;
                                                                                            }
                                                                                            map3.put(strF11, Float.valueOf(fT3));
                                                                                        }
                                                                                        if (!Float.isNaN(fA5)) {
                                                                                            map2 = yfdVar2.p0;
                                                                                            if (map2 == null) {
                                                                                                map2 = new HashMap();
                                                                                                yfdVar2.p0 = map2;
                                                                                            }
                                                                                            map2.put(strF11, Float.valueOf(fA5));
                                                                                        }
                                                                                        if (Float.isNaN(fA4)) {
                                                                                            map = yfdVar2.q0;
                                                                                            if (map == null) {
                                                                                                map = new HashMap();
                                                                                                yfdVar2.q0 = map;
                                                                                            }
                                                                                            map.put(strF11, Float.valueOf(fA4));
                                                                                        }
                                                                                    } else {
                                                                                        mq50Var5 = mq50Var6;
                                                                                        ks3Var = ks3Var16;
                                                                                    }
                                                                                } else {
                                                                                    mq50Var5 = mq50Var6;
                                                                                    ks3Var = ks3Var16;
                                                                                    yfdVar2.q(ms3VarR5.f());
                                                                                }
                                                                                i10 = i11 + 1;
                                                                                ks3Var16 = ks3Var;
                                                                                mq50Var6 = mq50Var5;
                                                                            }
                                                                            mq50Var4 = mq50Var6;
                                                                            str9 = str9;
                                                                            it8 = it3;
                                                                            str9 = str9;
                                                                            str4 = str3;
                                                                            mq50Var6 = mq50Var4;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        str3 = str4;
                                                                    }
                                                                    mq50Var2 = mq50Var6;
                                                                    PrintStream printStream2 = System.err;
                                                                    StringBuilder sbV2 = d6e.v(str5, " contains should be an array \"");
                                                                    sbV2.append(ms3VarS14.f());
                                                                    sbV2.append(str9);
                                                                    printStream2.println(sbV2.toString());
                                                                    break;
                                                                case 8:
                                                                    yfdVar2.G0 = qs3Var8.s(str15).l();
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 9:
                                                                    yfdVar2.B0 = qs3Var8.s(str15).l();
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 10:
                                                                    if (qs3Var8.s(str15).f().equals("hFlow")) {
                                                                        yfdVar2.H0 = false;
                                                                    } else {
                                                                        yfdVar2.H0 = true;
                                                                    }
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 11:
                                                                    yfdVar2.A0 = qs3Var8.s(str15).l();
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                case 12:
                                                                    yfdVar2.r0 = q5x.getValueByString(qs3Var8.s(str15).f());
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                                default:
                                                                    z0v.u(qs3Var8, r5xVar.b(str5), r5xVar, str15, mq50Var6);
                                                                    mq50Var4 = mq50Var6;
                                                                    str9 = str9;
                                                                    str3 = str4;
                                                                    it8 = it3;
                                                                    str9 = str9;
                                                                    str4 = str3;
                                                                    mq50Var6 = mq50Var4;
                                                                    break;
                                                            }
                                                        } else {
                                                            mq50Var2 = mq50Var6;
                                                            str3 = str4;
                                                        }
                                                        mq50Var = mq50Var2;
                                                        b2 = 2;
                                                        break;
                                                    }
                                                    break;
                                                case 9:
                                                    z0v.J(0, r5xVar, str5, qs3Var8);
                                                default:
                                                    it4 = it4;
                                                    str3 = str4;
                                                    b2 = 2;
                                                    mq50Var = mq50Var6;
                                                    break;
                                            }
                                        } else {
                                            qs3Var = qs3Var4;
                                            it4 = it4;
                                            str3 = str4;
                                            mq50Var = mq50Var6;
                                            b2 = b10;
                                            z0v.K(r5xVar, mq50Var, str5, qs3Var8);
                                        }
                                    } else {
                                        qs3Var = qs3Var4;
                                        it4 = it4;
                                        str3 = str4;
                                        mq50Var = mq50Var6;
                                        b2 = b10;
                                        if (ms3VarS instanceof os3) {
                                            ((HashMap) mq50Var.c).put(str5, Integer.valueOf(ms3VarS.l()));
                                        }
                                    }
                                    str = str3;
                                    b4 = 1;
                                    b5 = 0;
                                    continue;
                                    b12 = b4;
                                    mq50Var6 = mq50Var;
                                    b11 = b5;
                                    b10 = b2;
                                    qs3Var4 = qs3Var;
                                    it4 = it4;
                                    b9 = 6;
                                    str4 = str;
                                    break;
                            }
                            b4 = 1;
                            b5 = 0;
                            b12 = b4;
                            mq50Var6 = mq50Var;
                            b11 = b5;
                            b10 = b2;
                            qs3Var4 = qs3Var;
                            it4 = it4;
                            b9 = 6;
                            str4 = str;
                        }
                        return Unit.a;
                    }
                    Object objR = ((znk) list.get(i)).r();
                    v76 v76Var2 = objR instanceof v76 ? (v76) objR : v76Var;
                    if (v76Var2 != null) {
                        Object obj4 = v76Var2.b.b;
                        x76 x76Var = n86Var.b;
                        x76Var.getClass();
                        String string2 = obj4.toString();
                        qs3 qs3Var9 = x76Var.a;
                        ms3 ms3VarY4 = qs3Var9.y(string2);
                        if ((ms3VarY4 instanceof qs3 ? (qs3) ms3VarY4 : null) == null) {
                            qs3Var9.E(string2, new qs3(new char[0]));
                        }
                        ms3 ms3VarS15 = qs3Var9.s(string2);
                        if (!(ms3VarS15 instanceof qs3)) {
                            StringBuilder sbU = u.u("no object found for key <", string2, ">, found [");
                            sbU.append(ms3VarS15.n());
                            sbU.append("] : ");
                            sbU.append(ms3VarS15);
                            throw new CLParsingException(sbU.toString(), qs3Var9);
                        }
                        v76Var2.c.invoke(new f76(obj4, (qs3) ms3VarS15));
                    }
                    n86Var.g.add(v76Var2);
                    i++;
                    v76Var = null;
                }
                break;
            case 2:
                return new dik(((toj) obj3).f, (o5o) obj2, (s5o) obj);
            case 3:
                zis zisVar = (zis) ((uhl) obj3).getValue();
                if (zisVar != null) {
                    float f4 = zisVar.b;
                    float f5 = zisVar.d;
                    float f6 = zisVar.a;
                    float f7 = zisVar.c;
                    View view = (View) obj2;
                    xxu xxuVar = (xxu) obj;
                    if (f7 - f6 != 0.0f && f5 - f4 != 0.0f) {
                        mng mngVar = new mng(xxuVar, (byte) 16);
                        view.getClass();
                        try {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (f7 - f6), (int) (f5 - f4), Bitmap.Config.ARGB_8888);
                            Context context = view.getContext();
                            if (context == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                            }
                            PixelCopy.request(((Activity) context).getWindow(), o41.b0(zisVar), bitmapCreateBitmap, new mw1(mngVar, bitmapCreateBitmap, b10), new Handler(Looper.getMainLooper()));
                        } catch (Exception e2) {
                            mngVar.invoke(new scg(e2));
                        }
                    }
                }
                return Unit.a;
            case 4:
                pfx pfxVar = (pfx) obj;
                return new ack((String) obj3, ((toj) obj2).f.getMapboxMapDeprecated(), (yir) ((nqw) pfxVar.c).getValue(), (q82) ((nqw) pfxVar.d).getValue(), (xwr) ((nqw) pfxVar.f).getValue(), (arw) ((nqw) pfxVar.e).getValue(), (khy) ((nqw) pfxVar.g).getValue());
            case 5:
                return b();
            default:
                zks zksVar = (zks) obj3;
                if (!zksVar.b) {
                    zksVar.b = true;
                    Application application = (Application) obj2;
                    if (application != null) {
                        application.unregisterActivityLifecycleCallbacks(wg30.b);
                    }
                    wg30 wg30Var = wg30.b;
                    String event = ((EventPayload) obj).getEvent();
                    event.getClass();
                    wg30.c.remove(event);
                    si30 si30Var = si30.a;
                    si30.c("trackAndPresent lifecycle cleanup completed", null, 0, 6);
                }
                return Unit.a;
        }
    }
}
