package defpackage;

import androidx.compose.ui.node.Owner;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wa1 extends unh implements Function2 {
    public static final wa1 A;
    public static final wa1 B;
    public static final wa1 C;
    public static final wa1 D;
    public static final wa1 E;
    public static final wa1 F;
    public static final wa1 G;
    public static final wa1 H;
    public static final wa1 I;
    public static final wa1 J;
    public static final wa1 i;
    public static final wa1 j;
    public static final wa1 k;
    public static final wa1 l;
    public static final wa1 m;
    public static final wa1 n;
    public static final wa1 o;
    public static final wa1 p;
    public static final wa1 q;
    public static final wa1 r;
    public static final wa1 s;
    public static final wa1 t;
    public static final wa1 u;
    public static final wa1 v;
    public static final wa1 w;
    public static final wa1 x;
    public static final wa1 y;
    public static final wa1 z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 2;
        i = new wa1(i2, (byte) 0);
        j = new wa1(i2, (byte) 1);
        k = new wa1(i2, (byte) 2);
        l = new wa1(i2, (byte) 3);
        m = new wa1(i2, (byte) 4);
        n = new wa1(i2, (byte) 5);
        o = new wa1(i2, (byte) 6);
        p = new wa1(i2, (byte) 7);
        q = new wa1(i2, (byte) 8);
        r = new wa1(i2, (byte) 9);
        s = new wa1(i2, (byte) 10);
        t = new wa1(i2, (byte) 11);
        u = new wa1(i2, (byte) 12);
        v = new wa1(i2, HttpConstants.CR);
        w = new wa1(i2, (byte) 14);
        x = new wa1(i2, (byte) 15);
        y = new wa1(i2, (byte) 16);
        z = new wa1(i2, (byte) 17);
        A = new wa1(i2, (byte) 18);
        B = new wa1(i2, (byte) 19);
        C = new wa1(i2, (byte) 20);
        D = new wa1(i2, (byte) 21);
        E = new wa1(i2, (byte) 22);
        F = new wa1(i2, (byte) 23);
        G = new wa1(i2, (byte) 24);
        H = new wa1(i2, (byte) 25);
        I = new wa1(i2, (byte) 26);
        J = new wa1(i2, (byte) 27);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa1(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        b4e b4eVar;
        int i2 = 1;
        switch (this.h) {
            case 0:
                szr.O((bvh) obj).setUpdateBlock((Function1) obj2);
                return Unit.a;
            case 1:
                szr.O((bvh) obj).setReleaseBlock((Function1) obj2);
                return Unit.a;
            case 2:
                szr.O((bvh) obj).setModifier((o7l) obj2);
                return Unit.a;
            case 3:
                szr.O((bvh) obj).setDensity((j39) obj2);
                return Unit.a;
            case 4:
                szr.O((bvh) obj).setLifecycleOwner((l8i) obj2);
                return Unit.a;
            case 5:
                szr.O((bvh) obj).setSavedStateRegistryOwner((iqu) obj2);
                return Unit.a;
            case 6:
                ik20 ik20VarO = szr.O((bvh) obj);
                int i3 = ya1.a[((huh) obj2).ordinal()];
                if (i3 == 1) {
                    i2 = 0;
                } else if (i3 != 2) {
                    k530.a();
                    return null;
                }
                ik20VarO.setLayoutDirection(i2);
                return Unit.a;
            case 7:
                long j2 = ((uug) obj).a;
                long j3 = ((uug) obj2).a;
                Map map = hp20.a;
                return uq50.b0(400.0f, 1, new uug(4294967297L));
            case 8:
                ((Number) obj2).intValue();
                ((bvh) ((jk5) obj)).getClass();
                return Unit.a;
            case 9:
                ((bvh) ((jk5) obj)).c0((j39) obj2);
                return Unit.a;
            case 10:
                huh huhVar = (huh) obj2;
                bvh bvhVar = (bvh) ((jk5) obj);
                if (bvhVar.A != huhVar) {
                    bvhVar.A = huhVar;
                    bvhVar.F();
                    bvh bvhVarW = bvhVar.w();
                    if (bvhVarW != null) {
                        bvhVarW.D();
                    } else {
                        Owner owner = bvhVar.o;
                        if (owner != null) {
                            ((a41) owner).invalidate();
                        }
                    }
                    bvhVar.E();
                    for (n7l n7lVar = (n7l) bvhVar.G.g; n7lVar != null; n7lVar = n7lVar.g) {
                        n7lVar.D();
                    }
                }
                return Unit.a;
            case 11:
                ((bvh) ((jk5) obj)).g0((mok) obj2);
                return Unit.a;
            case 12:
                ((bvh) ((jk5) obj)).h0((o7l) obj2);
                return Unit.a;
            case 13:
                ((bvh) ((jk5) obj)).b0((hm5) obj2);
                return Unit.a;
            case 14:
                ((bvh) ((jk5) obj)).i0((zj20) obj2);
                return Unit.a;
            case 15:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                return arrayList;
            case 16:
                return (Unit) obj;
            case 17:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 18:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 19:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 20:
                put putVar = (put) obj;
                int i4 = ((put) obj2).a;
                return putVar;
            case 21:
                return (String) obj;
            case 22:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 23:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case 24:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).getClass();
                return bool;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                j7 j7Var = (j7) obj;
                j7 j7Var2 = (j7) obj2;
                if (j7Var == null || (str = j7Var.a) == null) {
                    str = j7Var2.a;
                }
                if (j7Var == null || (b4eVar = j7Var.b) == null) {
                    b4eVar = j7Var2.b;
                }
                return new j7(str, b4eVar);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return obj == null ? obj2 : obj;
            default:
                Map map2 = (Map) obj;
                Map map3 = (Map) obj2;
                map2.getClass();
                map3.getClass();
                return ghz.e(map2, map3, giv.p);
        }
    }
}
