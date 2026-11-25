package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sk00 extends lwx implements Function2 {
    public t60 h;
    public tfg i;
    public dl j;
    public t60 k;
    public v3w l;
    public tfg m;
    public byte n;
    public final /* synthetic */ dl o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk00(dl dlVar, long j, Continuation continuation) {
        super(2, continuation);
        this.o = dlVar;
        this.p = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new sk00(this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((sk00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0346  */
    /* JADX WARN: Code duplicated, block: B:104:0x034b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0352  */
    /* JADX WARN: Code duplicated, block: B:107:0x0355  */
    /* JADX WARN: Code duplicated, block: B:109:0x0359  */
    /* JADX WARN: Code duplicated, block: B:110:0x035c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0394  */
    /* JADX WARN: Code duplicated, block: B:117:0x039d  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:130:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:133:0x0410  */
    /* JADX WARN: Code duplicated, block: B:135:0x041f  */
    /* JADX WARN: Code duplicated, block: B:138:0x049e  */
    /* JADX WARN: Code duplicated, block: B:139:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x04a4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:145:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf A[LOOP:1: B:32:0x00c9->B:34:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x014b  */
    /* JADX WARN: Code duplicated, block: B:41:0x018b  */
    /* JADX WARN: Code duplicated, block: B:42:0x018d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0190  */
    /* JADX WARN: Code duplicated, block: B:46:0x019b  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01de  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0212  */
    /* JADX WARN: Code duplicated, block: B:65:0x022d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0237 A[LOOP:0: B:63:0x022a->B:67:0x0237, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0263  */
    /* JADX WARN: Code duplicated, block: B:74:0x0280  */
    /* JADX WARN: Code duplicated, block: B:76:0x0288  */
    /* JADX WARN: Code duplicated, block: B:77:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0314  */
    /* JADX WARN: Code duplicated, block: B:93:0x0317  */
    /* JADX WARN: Code duplicated, block: B:95:0x031b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0321  */
    /* JADX WARN: Code duplicated, block: B:99:0x0325  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r22v2, types: [i99, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [t60, tfg] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objU;
        t60 t60Var;
        Object objR;
        tfg tfgVar;
        q9q q9qVar;
        long j;
        long j2;
        t60 t60Var2;
        dl dlVar;
        ?? r9;
        Object objS;
        t60 t60Var3;
        tfg tfgVar2;
        v3w v3wVar;
        ArrayList arrayList;
        Iterator it;
        char c;
        char c2;
        tfg tfgVarC0;
        Object objB;
        dl dlVar2;
        ?? r10;
        boolean zBooleanValue;
        Context context;
        n030 n030Var;
        ArrayList arrayList2;
        ?? r22;
        double d;
        vok vokVarK;
        vok vokVar;
        dl dlVar3;
        boolean z;
        String strB;
        String str;
        qf1 mf1Var;
        double d2;
        boolean z2;
        String strC;
        qf1 jf1Var;
        j80 j80Var;
        r60 r60Var;
        ?? x89Var;
        tfg tfgVarC1;
        i99 i99Var;
        u3w u3wVar;
        Resources resources;
        k60 k60Var;
        ?? r11;
        ?? K;
        qk00 qk00Var;
        String strL;
        ?? r12;
        ?? r29;
        nyv nyvVar;
        ryv ryvVar;
        tyv tyvVar;
        tfg tfgVarE;
        bpy bpyVar;
        long j3;
        ?? ValueOf;
        ArrayList arrayList3;
        tfg tfgVarC2;
        qk00 qk00Var2;
        String strL2;
        String str2;
        ?? r3;
        int length;
        boolean z3;
        String str3;
        int length2;
        String strSubstring;
        boolean z4;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.n;
        char c3 = 3;
        char c4 = 2;
        long j4 = this.p;
        dl dlVar4 = this.o;
        if (b == 0) {
            hzg.W(obj);
            this.n = (byte) 1;
            objU = dlVar4.u(j4, this);
            if (objU != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
            objU = obj;
        } else {
            if (b == 2) {
                t60Var = this.h;
                hzg.W(obj);
                objR = obj;
                tfgVar = (tfg) objR;
                q9qVar = (q9q) CollectionsKt.firstOrNull(tfgVar);
                if (q9qVar != null) {
                    j = 0;
                    j2 = q9qVar.d.a;
                } else {
                    j = 0;
                    j2 = 0;
                }
                this.h = t60Var;
                this.i = tfgVar;
                this.n = (byte) 3;
                t60Var2 = t60Var;
                long j5 = j2;
                dlVar = dlVar4;
                r9 = 0;
                objS = this.o.s(this.p, j5, this);
                if (objS != vo6Var) {
                    t60Var3 = t60Var2;
                    tfgVar2 = tfgVar;
                    v3wVar = (v3w) objS;
                    arrayList = new ArrayList(jz4.q(10, tfgVar2));
                    it = tfgVar2.b.iterator();
                    while (it.hasNext()) {
                        char c5 = c3;
                        long j6 = ((q9q) it.next()).d.a;
                        dlVar.getClass();
                        ri1 ri1Var = ri1.a;
                        Context context2 = (Context) dlVar.c;
                        ri1Var.getClass();
                        arrayList.add(new oeg(ri1.a(context2), d6e.j(j6, "photos/", "/image"), zdg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p);
                        c3 = c5;
                        c4 = c4;
                    }
                    c = c3;
                    c2 = c4;
                    tfgVarC0 = isg.c0(arrayList);
                    qf4 qf4Var = (qf4) dlVar.i;
                    this.h = r9;
                    this.i = r9;
                    this.j = dlVar;
                    this.k = t60Var3;
                    this.l = v3wVar;
                    this.m = tfgVarC0;
                    this.n = (byte) 4;
                    objB = qf4Var.a.b(ggc.CopyStickerFromActivityShare, this);
                    if (objB != vo6Var) {
                        dlVar2 = dlVar;
                        r10 = r9;
                    }
                }
                return vo6Var;
            }
            if (b == 3) {
                tfg tfgVar3 = this.i;
                t60 t60Var4 = this.h;
                hzg.W(obj);
                dlVar = dlVar4;
                r9 = 0;
                t60Var3 = t60Var4;
                j = 0;
                tfgVar2 = tfgVar3;
                objS = obj;
                v3wVar = (v3w) objS;
                arrayList = new ArrayList(jz4.q(10, tfgVar2));
                it = tfgVar2.b.iterator();
                while (it.hasNext()) {
                    char c6 = c3;
                    long j7 = ((q9q) it.next()).d.a;
                    dlVar.getClass();
                    ri1 ri1Var2 = ri1.a;
                    Context context3 = (Context) dlVar.c;
                    ri1Var2.getClass();
                    arrayList.add(new oeg(ri1.a(context3), d6e.j(j7, "photos/", "/image"), zdg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p);
                    c3 = c6;
                    c4 = c4;
                }
                c = c3;
                c2 = c4;
                tfgVarC0 = isg.c0(arrayList);
                qf4 qf4Var2 = (qf4) dlVar.i;
                this.h = r9;
                this.i = r9;
                this.j = dlVar;
                this.k = t60Var3;
                this.l = v3wVar;
                this.m = tfgVarC0;
                this.n = (byte) 4;
                objB = qf4Var2.a.b(ggc.CopyStickerFromActivityShare, this);
                if (objB != vo6Var) {
                    dlVar2 = dlVar;
                    r10 = r9;
                }
                return vo6Var;
            }
            if (b != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVarC0 = this.m;
            v3wVar = this.l;
            t60Var3 = this.k;
            dlVar2 = this.j;
            hzg.W(obj);
            dlVar = dlVar4;
            r10 = 0;
            c = 3;
            c2 = 2;
            j = 0;
            objB = obj;
        }
        zBooleanValue = ((Boolean) objB).booleanValue();
        context = (Context) dlVar2.c;
        n030Var = (n030) dlVar2.g;
        arrayList2 = new ArrayList();
        w89 w89Var = w89.Length;
        r22 = r10;
        bpy bpyVar2 = new bpy(R.string.stats_trail_length_label);
        m80 m80Var = t60Var3.l;
        i80 i80Var = m80Var.a;
        l80 l80Var = m80Var.b;
        d = l80Var.a;
        vokVarK = n030Var.k();
        vokVar = vok.Metric;
        dlVar3 = dlVar;
        if (vokVarK == vokVar) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strB = ec10.b(n3l.i(d));
        } else {
            strB = ec10.b(n3l.j(d));
        }
        str = strB;
        if (z) {
            str.getClass();
            mf1Var = new kf1(str);
        } else {
            str.getClass();
            mf1Var = new mf1(str);
        }
        arrayList2.add(new x89(w89Var, bpyVar2, new s89(mf1Var)));
        w89 w89Var2 = w89.ElevationGain;
        bpy bpyVar3 = new bpy(R.string.stats_elevation_gain_label);
        d2 = l80Var.b.b;
        if (n030Var.k() == vokVar) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            strC = ec10.c(d2);
        } else {
            strC = ec10.c(n3l.h(d2));
        }
        if (z2) {
            strC.getClass();
            jf1Var = new lf1(strC);
        } else {
            strC.getClass();
            jf1Var = new jf1(strC);
        }
        arrayList2.add(new x89(w89Var2, bpyVar3, new s89(jf1Var)));
        j80Var = l80Var.d;
        if (j80Var != null) {
            w89 w89Var3 = w89.TimeToComplete;
            bpy bpyVar4 = new bpy(R.string.estimated_time_label_short);
            z3 = true;
            String strA = vua.a(j80Var.a, true);
            str3 = j80Var.b;
            length2 = str3.length() - 1;
            while (true) {
                if (-1 < length2) {
                    strSubstring = "";
                    break;
                }
                z4 = z3;
                if (str3.charAt(length2) == '+') {
                    strSubstring = str3.substring(0, length2 + 1);
                    break;
                }
                length2--;
                z3 = z4;
            }
            arrayList2.add(new x89(w89Var3, bpyVar4, new s89(new hf1(strA, strSubstring))));
        }
        r60Var = t60Var3.c.g;
        if (Intrinsics.f(r60Var, m60.b)) {
            x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_loop), new t89(new w8g(R.drawable.ic_denali_loop)));
        } else if (Intrinsics.f(r60Var, o60.b)) {
            x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_out_and_back), new t89(new w8g(R.drawable.ic_denali_out_and_back)));
        } else if (Intrinsics.f(r60Var, p60.b)) {
            x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_point_to_point), new t89(new w8g(R.drawable.ic_denali_point_to_point)));
        } else {
            if (Intrinsics.f(r60Var, n60.b) && !Intrinsics.f(r60Var, q60.b)) {
                k530.a();
                return r22;
            }
            x89Var = r22;
        }
        if (x89Var != 0) {
            arrayList2.add(x89Var);
        }
        tfgVarC1 = isg.c0(arrayList2);
        i99Var = new i99(tfgVarC1);
        sf9 sf9VarE = sm30.E(Integer.valueOf(i80Var.c.a()));
        String strL3 = dl.l(t60Var3);
        String strQ0 = jq6.q0(i80Var.c, context);
        resources = context.getResources();
        resources.getClass();
        k60Var = t60Var3.b;
        if (k60Var != null) {
            r11 = k60Var.e;
        } else {
            r11 = r22;
        }
        if (r11 != 0) {
            length = r11.length();
            K = r11;
            if (length == 0) {
                K = r22;
            }
        } else {
            K = r22;
        }
        if (K == 0) {
            h70 h70Var = t60Var3.g.a;
            K = bb20.K(resources, h70Var.b, h70Var.f, h70Var.d);
        }
        u3wVar = new u3w(strL3, strQ0, K, sf9VarE.getIconSource(), sf9VarE.getIconTint());
        if (v3wVar != null) {
            strL = v3wVar.a;
        } else {
            strL = dl.l(t60Var3);
        }
        String str4 = strL;
        if (v3wVar != null) {
            r12 = v3wVar.b;
        } else {
            r12 = r22;
        }
        if (r12 == 0) {
            r29 = "";
        } else {
            r29 = r12;
        }
        nyvVar = nyv.e;
        ryvVar = ryv.e;
        tyvVar = tyv.e;
        vyv[] vyvVarArr = new vyv[5];
        vyvVarArr[0] = nyvVar;
        vyvVarArr[1] = qyv.e;
        vyvVarArr[c2] = ryvVar;
        vyvVarArr[c] = uyv.e;
        vyvVarArr[4] = tyvVar;
        tfgVarE = dlVar2.e(false, true, zBooleanValue, vyvVarArr);
        bpyVar = new bpy(R.string.share_trail_post_or_send_link_subtitle);
        j3 = t60Var3.f.d;
        ValueOf = Long.valueOf(j3);
        if (j3 == j) {
            ValueOf = r22;
        }
        arrayList3 = new ArrayList();
        if (v3wVar != null) {
            strL2 = dl.l(t60Var3);
            if (StringsKt.T(strL2)) {
                strL2 = v3wVar.a;
            }
            String host = Uri.parse(v3wVar.b).getHost();
            String strY = StringsKt.Y("www.", host != null ? host : "");
            str2 = v3wVar.c;
            r3 = str2;
            if (str2 == null) {
                r3 = r22;
            }
            p3w p3wVar = new p3w(strL2, strY, r3);
            vyv[] vyvVarArr2 = new vyv[5];
            vyvVarArr2[0] = oyv.e;
            vyvVarArr2[1] = nyvVar;
            vyvVarArr2[c2] = ryvVar;
            vyvVarArr2[c] = syv.e;
            vyvVarArr2[4] = tyvVar;
            arrayList3.add(new yj00(p3wVar, dlVar2.e(true, false, zBooleanValue, vyvVarArr2), new bpy(R.string.share_trail_send_link_subtitle), r22));
        }
        if (tfgVarC0.b.size() >= 4) {
            arrayList3.add(new yj00(new q3w(tfgVarC0, u3wVar), tfgVarE, bpyVar, i99Var));
        }
        if (!tfgVarC1.b.isEmpty()) {
            arrayList3.add(new yj00(new r3w(u3wVar), tfgVarE, bpyVar, i99Var));
            if (ValueOf != 0) {
                long jLongValue = ValueOf.longValue();
                ri1.a.getClass();
                String strA2 = ri1.a(context);
                String strValueOf = String.valueOf(jLongValue);
                String strA3 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
                strValueOf.getClass();
                arrayList3.add(new yj00(new s3w(u3wVar, new oeg(strA2, "transparent_polyline_map", new ydg(600, 600), null, strA3, false, null, false, false, null, null, strValueOf, "24", "10", null, 38888).p), tfgVarE, bpyVar, i99Var));
            }
        }
        tfgVarC2 = isg.c0(arrayList3);
        qk00Var = new qk00(str4, r29, tfgVarC2, null, false, null, new zj00(new bpy(R.string.share_this_trail_title), new bpy(R.string.share_trail_send_link_subtitle), null));
        if (tfgVarC2.b.isEmpty()) {
            qk00Var2 = null;
        } else {
            qk00Var2 = qk00Var;
        }
        if (qk00Var2 == null) {
            return null;
        }
        ((lbd) dlVar3.j).a.b(new wyv(null, null, null, null, String.valueOf(j4), null, null, new Long(qk00Var2.c.b.size()), null, null, null, null, null, null, ys0.Trail, 196319));
        return qk00Var2;
        t60Var = (t60) objU;
        if (t60Var == null) {
            return null;
        }
        this.h = t60Var;
        this.n = (byte) 2;
        objR = dlVar4.r(j4, this);
        if (objR != vo6Var) {
            tfgVar = (tfg) objR;
            q9qVar = (q9q) CollectionsKt.firstOrNull(tfgVar);
            if (q9qVar != null) {
                j = 0;
                j2 = q9qVar.d.a;
            } else {
                j = 0;
                j2 = 0;
            }
            this.h = t60Var;
            this.i = tfgVar;
            this.n = (byte) 3;
            t60Var2 = t60Var;
            long j8 = j2;
            dlVar = dlVar4;
            r9 = 0;
            objS = this.o.s(this.p, j8, this);
            if (objS != vo6Var) {
                t60Var3 = t60Var2;
                tfgVar2 = tfgVar;
                v3wVar = (v3w) objS;
                arrayList = new ArrayList(jz4.q(10, tfgVar2));
                it = tfgVar2.b.iterator();
                while (it.hasNext()) {
                    char c7 = c3;
                    long j9 = ((q9q) it.next()).d.a;
                    dlVar.getClass();
                    ri1 ri1Var3 = ri1.a;
                    Context context4 = (Context) dlVar.c;
                    ri1Var3.getClass();
                    arrayList.add(new oeg(ri1.a(context4), d6e.j(j9, "photos/", "/image"), zdg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p);
                    c3 = c7;
                    c4 = c4;
                }
                c = c3;
                c2 = c4;
                tfgVarC0 = isg.c0(arrayList);
                qf4 qf4Var3 = (qf4) dlVar.i;
                this.h = r9;
                this.i = r9;
                this.j = dlVar;
                this.k = t60Var3;
                this.l = v3wVar;
                this.m = tfgVarC0;
                this.n = (byte) 4;
                objB = qf4Var3.a.b(ggc.CopyStickerFromActivityShare, this);
                if (objB != vo6Var) {
                    dlVar2 = dlVar;
                    r10 = r9;
                    zBooleanValue = ((Boolean) objB).booleanValue();
                    context = (Context) dlVar2.c;
                    n030Var = (n030) dlVar2.g;
                    arrayList2 = new ArrayList();
                    w89 w89Var4 = w89.Length;
                    r22 = r10;
                    bpy bpyVar5 = new bpy(R.string.stats_trail_length_label);
                    m80 m80Var2 = t60Var3.l;
                    i80 i80Var2 = m80Var2.a;
                    l80 l80Var2 = m80Var2.b;
                    d = l80Var2.a;
                    vokVarK = n030Var.k();
                    vokVar = vok.Metric;
                    dlVar3 = dlVar;
                    if (vokVarK == vokVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        strB = ec10.b(n3l.i(d));
                    } else {
                        strB = ec10.b(n3l.j(d));
                    }
                    str = strB;
                    if (z) {
                        str.getClass();
                        mf1Var = new kf1(str);
                    } else {
                        str.getClass();
                        mf1Var = new mf1(str);
                    }
                    arrayList2.add(new x89(w89Var4, bpyVar5, new s89(mf1Var)));
                    w89 w89Var5 = w89.ElevationGain;
                    bpy bpyVar6 = new bpy(R.string.stats_elevation_gain_label);
                    d2 = l80Var2.b.b;
                    if (n030Var.k() == vokVar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        strC = ec10.c(d2);
                    } else {
                        strC = ec10.c(n3l.h(d2));
                    }
                    if (z2) {
                        strC.getClass();
                        jf1Var = new lf1(strC);
                    } else {
                        strC.getClass();
                        jf1Var = new jf1(strC);
                    }
                    arrayList2.add(new x89(w89Var5, bpyVar6, new s89(jf1Var)));
                    j80Var = l80Var2.d;
                    if (j80Var != null) {
                        w89 w89Var6 = w89.TimeToComplete;
                        bpy bpyVar7 = new bpy(R.string.estimated_time_label_short);
                        z3 = true;
                        String strA4 = vua.a(j80Var.a, true);
                        str3 = j80Var.b;
                        length2 = str3.length() - 1;
                        while (true) {
                            if (-1 < length2) {
                                strSubstring = "";
                                break;
                            }
                            z4 = z3;
                            if (str3.charAt(length2) == '+') {
                                strSubstring = str3.substring(0, length2 + 1);
                                break;
                            }
                            length2--;
                            z3 = z4;
                        }
                        arrayList2.add(new x89(w89Var6, bpyVar7, new s89(new hf1(strA4, strSubstring))));
                    }
                    r60Var = t60Var3.c.g;
                    if (Intrinsics.f(r60Var, m60.b)) {
                        x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_loop), new t89(new w8g(R.drawable.ic_denali_loop)));
                    } else if (Intrinsics.f(r60Var, o60.b)) {
                        x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_out_and_back), new t89(new w8g(R.drawable.ic_denali_out_and_back)));
                    } else if (Intrinsics.f(r60Var, p60.b)) {
                        x89Var = new x89(w89.RouteType, new bpy(R.string.stats_trail_type_point_to_point), new t89(new w8g(R.drawable.ic_denali_point_to_point)));
                    } else {
                        if (Intrinsics.f(r60Var, n60.b)) {
                        }
                        x89Var = r22;
                    }
                    if (x89Var != 0) {
                        arrayList2.add(x89Var);
                    }
                    tfgVarC1 = isg.c0(arrayList2);
                    i99Var = new i99(tfgVarC1);
                    sf9 sf9VarE2 = sm30.E(Integer.valueOf(i80Var2.c.a()));
                    String strL4 = dl.l(t60Var3);
                    String strQ1 = jq6.q0(i80Var2.c, context);
                    resources = context.getResources();
                    resources.getClass();
                    k60Var = t60Var3.b;
                    if (k60Var != null) {
                        r11 = k60Var.e;
                    } else {
                        r11 = r22;
                    }
                    if (r11 != 0) {
                        length = r11.length();
                        K = r11;
                        if (length == 0) {
                            K = r22;
                        }
                    } else {
                        K = r22;
                    }
                    if (K == 0) {
                        h70 h70Var2 = t60Var3.g.a;
                        K = bb20.K(resources, h70Var2.b, h70Var2.f, h70Var2.d);
                    }
                    u3wVar = new u3w(strL4, strQ1, K, sf9VarE2.getIconSource(), sf9VarE2.getIconTint());
                    if (v3wVar != null) {
                        strL = v3wVar.a;
                    } else {
                        strL = dl.l(t60Var3);
                    }
                    String str5 = strL;
                    if (v3wVar != null) {
                        r12 = v3wVar.b;
                    } else {
                        r12 = r22;
                    }
                    if (r12 == 0) {
                        r29 = "";
                    } else {
                        r29 = r12;
                    }
                    nyvVar = nyv.e;
                    ryvVar = ryv.e;
                    tyvVar = tyv.e;
                    vyv[] vyvVarArr3 = new vyv[5];
                    vyvVarArr3[0] = nyvVar;
                    vyvVarArr3[1] = qyv.e;
                    vyvVarArr3[c2] = ryvVar;
                    vyvVarArr3[c] = uyv.e;
                    vyvVarArr3[4] = tyvVar;
                    tfgVarE = dlVar2.e(false, true, zBooleanValue, vyvVarArr3);
                    bpyVar = new bpy(R.string.share_trail_post_or_send_link_subtitle);
                    j3 = t60Var3.f.d;
                    ValueOf = Long.valueOf(j3);
                    if (j3 == j) {
                        ValueOf = r22;
                    }
                    arrayList3 = new ArrayList();
                    if (v3wVar != null) {
                        strL2 = dl.l(t60Var3);
                        if (StringsKt.T(strL2)) {
                            strL2 = v3wVar.a;
                        }
                        String host2 = Uri.parse(v3wVar.b).getHost();
                        String strY2 = StringsKt.Y("www.", host2 != null ? host2 : "");
                        str2 = v3wVar.c;
                        r3 = str2;
                        if (str2 == null) {
                            r3 = r22;
                        }
                        p3w p3wVar2 = new p3w(strL2, strY2, r3);
                        vyv[] vyvVarArr4 = new vyv[5];
                        vyvVarArr4[0] = oyv.e;
                        vyvVarArr4[1] = nyvVar;
                        vyvVarArr4[c2] = ryvVar;
                        vyvVarArr4[c] = syv.e;
                        vyvVarArr4[4] = tyvVar;
                        arrayList3.add(new yj00(p3wVar2, dlVar2.e(true, false, zBooleanValue, vyvVarArr4), new bpy(R.string.share_trail_send_link_subtitle), r22));
                    }
                    if (tfgVarC0.b.size() >= 4) {
                        arrayList3.add(new yj00(new q3w(tfgVarC0, u3wVar), tfgVarE, bpyVar, i99Var));
                    }
                    if (!tfgVarC1.b.isEmpty()) {
                        arrayList3.add(new yj00(new r3w(u3wVar), tfgVarE, bpyVar, i99Var));
                        if (ValueOf != 0) {
                            long jLongValue2 = ValueOf.longValue();
                            ri1.a.getClass();
                            String strA5 = ri1.a(context);
                            String strValueOf2 = String.valueOf(jLongValue2);
                            String strA6 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
                            strValueOf2.getClass();
                            arrayList3.add(new yj00(new s3w(u3wVar, new oeg(strA5, "transparent_polyline_map", new ydg(600, 600), null, strA6, false, null, false, false, null, null, strValueOf2, "24", "10", null, 38888).p), tfgVarE, bpyVar, i99Var));
                        }
                    }
                    tfgVarC2 = isg.c0(arrayList3);
                    qk00Var = new qk00(str5, r29, tfgVarC2, null, false, null, new zj00(new bpy(R.string.share_this_trail_title), new bpy(R.string.share_trail_send_link_subtitle), null));
                    if (tfgVarC2.b.isEmpty()) {
                        qk00Var2 = qk00Var;
                    } else {
                        qk00Var2 = null;
                    }
                    if (qk00Var2 == null) {
                        return null;
                    }
                    ((lbd) dlVar3.j).a.b(new wyv(null, null, null, null, String.valueOf(j4), null, null, new Long(qk00Var2.c.b.size()), null, null, null, null, null, null, ys0.Trail, 196319));
                    return qk00Var2;
                }
            }
        }
        return vo6Var;
    }
}
