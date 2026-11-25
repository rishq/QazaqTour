package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u1s {
    public final Context a;
    public final gq8 b;
    public final xvh c;
    public final xvh d;
    public final xvh e;
    public final nxa f;
    public final yg5 g;
    public final zbg h;
    public final mj6 i;
    public final c6j j;
    public final yg5 k;
    public final ArrayList l;

    public u1s(Context context, gq8 gq8Var, xvh xvhVar, xvh xvhVar2, xvh xvhVar3, nxa nxaVar, yg5 yg5Var, zbg zbgVar) {
        this.a = context;
        this.b = gq8Var;
        this.c = xvhVar;
        this.d = xvhVar2;
        this.e = xvhVar3;
        this.f = nxaVar;
        this.g = yg5Var;
        this.h = zbgVar;
        yrx yrxVarF = ln1.f();
        pi9 pi9Var = pi9.a;
        this.i = al6.J(f.d(yrxVarF, boj.a.e).plus(new yp1(this)));
        g3y g3yVar = new g3y(this);
        c6j c6jVar = new c6j(this, g3yVar);
        this.j = c6jVar;
        g7 g7Var = new g7(yg5Var);
        g7Var.e(new wq3((byte) 2), n5g.class);
        byte b = 5;
        g7Var.e(new wq3(b), String.class);
        g7Var.e(new wq3((byte) 1), Uri.class);
        byte b2 = 4;
        g7Var.e(new wq3(b2), Uri.class);
        byte b3 = 3;
        g7Var.e(new wq3(b3), Integer.class);
        byte b4 = 0;
        g7Var.e(new wq3(b4), byte[].class);
        up10 up10Var = new up10();
        ArrayList arrayList = (ArrayList) g7Var.d;
        arrayList.add(new Pair(up10Var, Uri.class));
        arrayList.add(new Pair(new owc(zbgVar.a), File.class));
        g7Var.f(new i5g(xvhVar3, xvhVar2, zbgVar.c), Uri.class);
        g7Var.f(new u62(b), File.class);
        g7Var.f(new u62(b4), Uri.class);
        g7Var.f(new u62(b3), Uri.class);
        g7Var.f(new u62((byte) 6), Uri.class);
        g7Var.f(new u62(b2), Drawable.class);
        g7Var.f(new u62((byte) 1), Bitmap.class);
        g7Var.f(new u62((byte) 2), ByteBuffer.class);
        mc3 mc3Var = new mc3(zbgVar.d, zbgVar.e);
        ArrayList arrayList2 = (ArrayList) g7Var.f;
        arrayList2.add(mc3Var);
        List listU0 = cn3.u0((ArrayList) g7Var.b);
        this.k = new yg5(listU0, cn3.u0((ArrayList) g7Var.c), cn3.u0(arrayList), cn3.u0((ArrayList) g7Var.e), cn3.u0(arrayList2));
        this.l = CollectionsKt.t0(listU0, new hoa(this, g3yVar, c6jVar));
        new AtomicBoolean(false);
    }

    public static void d(eua euaVar, zdy zdyVar, lxa lxaVar) {
        rcg rcgVar = euaVar.b;
        if (zdyVar instanceof bq00) {
            mp00 mp00VarA = rcgVar.j.a((bq00) zdyVar, euaVar);
            if (!(mp00VarA instanceof p5n)) {
                lxaVar.getClass();
                mp00VarA.a();
            }
        }
        lxaVar.getClass();
        qcg qcgVar = rcgVar.d;
        if (qcgVar != null) {
            qcgVar.m(rcgVar, euaVar);
        }
    }

    public final c6j a(rcg rcgVar) {
        return new c6j((Object) ln1.i(this.i, null, new oa0((Object) this, (Object) rcgVar, (Continuation) null, (byte) 25), 3), (byte) 6);
    }

    public final Object b(rcg rcgVar, yk6 yk6Var) {
        pi9 pi9Var = pi9.a;
        return ln1.K0(boj.a.e, new riq((Object) this, (Object) rcgVar, (Continuation) null, (byte) 11), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ce A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00c4, B:45:0x00ce, B:48:0x00d7, B:50:0x00e5, B:51:0x00e8), top: B:102:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00c4, B:45:0x00ce, B:48:0x00d7, B:50:0x00e5, B:51:0x00e8), top: B:102:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135 A[Catch: all -> 0x0165, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x0144 A[Catch: all -> 0x0165, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151 A[Catch: all -> 0x0165, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x015e A[Catch: all -> 0x0165, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0167 A[Catch: all -> 0x0165, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x016b A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x017c A[Catch: all -> 0x0165, TRY_ENTER, TryCatch #4 {all -> 0x0165, blocks: (B:61:0x012f, B:63:0x0135, B:70:0x0157, B:72:0x015e, B:66:0x0144, B:69:0x0151, B:77:0x0167, B:79:0x016b, B:82:0x017c, B:83:0x0181), top: B:109:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0194 A[Catch: all -> 0x01a2, TryCatch #3 {all -> 0x01a2, blocks: (B:90:0x0190, B:92:0x0194, B:94:0x019e, B:95:0x01a1, B:98:0x01a4), top: B:108:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x019e A[Catch: all -> 0x01a2, TryCatch #3 {all -> 0x01a2, blocks: (B:90:0x0190, B:92:0x0194, B:94:0x019e, B:95:0x01a1, B:98:0x01a4), top: B:108:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4 A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #3 {all -> 0x01a2, blocks: (B:90:0x0190, B:92:0x0194, B:94:0x019e, B:95:0x01a1, B:98:0x01a4), top: B:108:0x0190 }] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ba, code lost:
    
        if (defpackage.oo3.t(r0, r2) == r3) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.rcg r21, int r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1s.c(rcg, int, yk6):java.lang.Object");
    }
}
