package defpackage;

import android.view.SurfaceView;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class x4h implements Function1 {
    public final /* synthetic */ byte b;
    public static final x4h c = new x4h(0);
    public static final x4h d = new x4h(1);
    public static final x4h e = new x4h(2);
    public static final x4h f = new x4h(3);
    public static final x4h g = new x4h(4);
    public static final x4h h = new x4h(5);
    public static final x4h i = new x4h(6);
    public static final x4h j = new x4h(7);
    public static final x4h k = new x4h(8);
    public static final x4h l = new x4h(9);
    public static final x4h m = new x4h(10);
    public static final x4h n = new x4h(11);
    public static final x4h o = new x4h(12);
    public static final x4h p = new x4h(HttpConstants.CR);
    public static final x4h q = new x4h(14);
    public static final x4h r = new x4h(15);
    public static final x4h s = new x4h(16);
    public static final x4h t = new x4h(17);
    public static final x4h u = new x4h(18);
    public static final x4h v = new x4h(19);
    public static final x4h w = new x4h(20);
    public static final x4h x = new x4h(21);
    public static final x4h y = new x4h(22);
    public static final x4h z = new x4h(23);
    public static final x4h A = new x4h(24);
    public static final x4h B = new x4h(25);
    public static final x4h C = new x4h(26);
    public static final x4h D = new x4h(27);
    public static final x4h E = new x4h(28);
    public static final x4h F = new x4h(29);

    public /* synthetic */ x4h(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        vmh type;
        List upperBounds;
        switch (this.b) {
            case 0:
                vfh vfhVar = (vfh) obj;
                vfhVar.getClass();
                return zms.b(vbh.E(kf60.E(vfhVar.getType())));
            case 1:
                z9l z9lVar = (z9l) obj;
                Map map = d5h.a;
                z9lVar.getClass();
                lc20 lc20VarM = psg.M(b5h.b, z9lVar.d().j(j2x.t));
                return (lc20VarM == null || (type = lc20VarM.getType()) == null) ? oua.c(mua.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
            case 2:
                z9l z9lVar2 = (z9l) obj;
                pk5 pk5Var = fbh.d;
                z9lVar2.getClass();
                List list = (List) bb20.V(z9lVar2.I(fbh.f).g, l1i.j[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof yo3) {
                        arrayList.add(obj2);
                    }
                }
                return (eh8) CollectionsKt.U(arrayList);
            case 3:
                Class<?> returnType = ((Method) obj).getReturnType();
                returnType.getClass();
                return zms.b(returnType);
            case 4:
                z5c z5cVar = (z5c) obj;
                z5c z5cVar2 = odh.a;
                z5cVar.getClass();
                z5cVar.a(ndh.a);
                z5cVar.a(ndh.b);
                z5cVar.a(ndh.c);
                z5cVar.a(ndh.d);
                z5cVar.a(ndh.e);
                z5cVar.a(ndh.f);
                z5cVar.a(ndh.g);
                z5cVar.a(ndh.h);
                z5cVar.a(ndh.i);
                z5cVar.a(ndh.j);
                z5cVar.a(ndh.k);
                z5cVar.a(ndh.l);
                z5cVar.a(qmv.a);
                return Unit.a;
            case 5:
                ekr ekrVar = (ekr) obj;
                Regex regex = cfh.b;
                ekrVar.getClass();
                return p69.e.o(ekrVar) + " | " + peu.b(ekrVar).q();
            case 6:
                ikh ikhVar = (ikh) obj;
                Regex regex2 = cfh.b;
                ikhVar.getClass();
                return ikhVar.a() + " | " + iym.G(ikhVar);
            case 7:
                q4e q4eVar = (q4e) obj;
                Regex regex3 = cfh.b;
                q4eVar.getClass();
                return p69.e.o(q4eVar) + " | " + peu.c(q4eVar).t();
            case 8:
                Method method = (Method) obj;
                Regex regex4 = cfh.b;
                method.getClass();
                return bti.W(method);
            case 9:
                bkh bkhVar = (bkh) obj;
                Regex regex5 = cfh.b;
                bkhVar.getClass();
                return String.valueOf(iym.F(bkhVar));
            case 10:
                Constructor constructor = (Constructor) obj;
                Regex regex6 = cfh.b;
                constructor.getClass();
                return bti.U(constructor);
            case 11:
                Field field = (Field) obj;
                Regex regex7 = cfh.b;
                return field.getName() + ' ' + field.getType();
            case 12:
                fgh fghVar = (fgh) obj;
                fghVar.getClass();
                peh pehVarO = fghVar.o();
                igh ighVar = pehVarO instanceof igh ? (igh) pehVarO : null;
                if (ighVar == null || (upperBounds = ighVar.getUpperBounds()) == null) {
                    return null;
                }
                return (fgh) CollectionsKt.firstOrNull(upperBounds);
            case 13:
                Pair pair = (Pair) obj;
                pair.getClass();
                return ((String) pair.b) + " = " + ((wjh) pair.c);
            case 14:
                SurfaceView surfaceView = (SurfaceView) obj;
                if (surfaceView != null) {
                    return Integer.valueOf(surfaceView.getId());
                }
                return null;
            case 15:
                ((Number) obj).intValue();
                return null;
            case 16:
                tns tnsVar = (tns) obj;
                int i2 = oxh.v;
                tnsVar.getClass();
                return Boolean.valueOf(!tnsVar.i());
            case 17:
                gcw gcwVar = (gcw) obj;
                dgh[] dghVarArr = byh.m;
                gcwVar.getClass();
                return gcwVar;
            case 18:
                tns tnsVar2 = (tns) obj;
                int i3 = dyh.p;
                tnsVar2.getClass();
                return Boolean.valueOf(tnsVar2.i());
            case 19:
                kuk kukVar = (kuk) obj;
                int i4 = dyh.p;
                kukVar.getClass();
                return kukVar.g();
            case 20:
                int i5 = dyh.p;
                do4 do4VarC = ((vmh) obj).c0().C();
                if (do4VarC instanceof x9l) {
                    return (x9l) do4VarC;
                }
                return null;
            case 21:
                ((Number) obj).intValue();
                return null;
            case 22:
                a0t a0tVar = a0t.k;
                ((ckl) obj).getClass();
                return Boolean.TRUE;
            case 23:
                return obj.toString();
            case 24:
                e120 e120Var = (e120) obj;
                e120Var.getClass();
                return Boolean.valueOf(e120Var.c == x120.Trail);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                e120 e120Var2 = (e120) obj;
                e120Var2.getClass();
                return Long.valueOf(e120Var2.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.h = tos.a.b(xwn.class);
                oolVar.f = false;
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = true;
                oolVar.g = false;
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.h = tos.a.b(rwn.class);
                oolVar2.f = false;
                oolVar2.a(-1);
                Unit unit2 = Unit.a;
                oolVar2.f = true;
                oolVar2.g = false;
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ool oolVar3 = (ool) obj;
                oolVar3.getClass();
                oolVar3.h = tos.a.b(xwn.class);
                oolVar3.f = false;
                oolVar3.a(-1);
                Unit unit3 = Unit.a;
                oolVar3.f = true;
                oolVar3.g = false;
                return Unit.a;
            default:
                ool oolVar4 = (ool) obj;
                oolVar4.getClass();
                oolVar4.h = tos.a.b(mwn.class);
                oolVar4.f = false;
                oolVar4.a(-1);
                Unit unit4 = Unit.a;
                oolVar4.f = true;
                oolVar4.g = false;
                return Unit.a;
        }
    }
}
