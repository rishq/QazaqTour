package defpackage;

import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class hbw implements Function1 {
    public final /* synthetic */ byte b;
    public static final hbw c = new hbw((byte) 0);
    public static final hbw d = new hbw((byte) 1);
    public static final hbw e = new hbw((byte) 2);
    public static final hbw f = new hbw((byte) 3);
    public static final hbw g = new hbw((byte) 4);
    public static final hbw h = new hbw((byte) 5);
    public static final hbw i = new hbw((byte) 6);
    public static final hbw j = new hbw((byte) 7);
    public static final hbw k = new hbw((byte) 8);
    public static final hbw l = new hbw((byte) 9);
    public static final hbw m = new hbw((byte) 10);
    public static final hbw n = new hbw((byte) 11);
    public static final hbw o = new hbw((byte) 12);
    public static final hbw p = new hbw(HttpConstants.CR);
    public static final hbw q = new hbw((byte) 14);
    public static final hbw r = new hbw((byte) 15);
    public static final hbw s = new hbw((byte) 16);
    public static final hbw t = new hbw((byte) 17);
    public static final hbw u = new hbw((byte) 18);
    public static final hbw v = new hbw((byte) 19);
    public static final hbw w = new hbw((byte) 20);
    public static final hbw x = new hbw((byte) 21);
    public static final hbw y = new hbw((byte) 22);
    public static final hbw z = new hbw((byte) 23);
    public static final hbw A = new hbw((byte) 24);
    public static final hbw B = new hbw((byte) 25);
    public static final hbw C = new hbw((byte) 26);
    public static final hbw D = new hbw((byte) 27);
    public static final hbw E = new hbw((byte) 28);

    public hbw(b89 b89Var) {
        this.b = (byte) 29;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0180  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        fw3 fw3VarB;
        String strG;
        qww qwwVar = null;
        boolean z2 = true;
        switch (this.b) {
            case 0:
                fw3 fw3Var = (fw3) obj;
                fw3Var.getClass();
                vmh returnType = fw3Var.getReturnType();
                returnType.getClass();
                return returnType;
            case 1:
                od10 od10Var = (od10) obj;
                od10Var.getClass();
                return Boolean.valueOf(od10Var instanceof rzr);
            case 2:
                do4 do4VarC = ((od10) obj).c0().C();
                if (do4VarC == null) {
                    return Boolean.FALSE;
                }
                ckl name = do4VarC.getName();
                evd evdVar = v6h.f;
                return Boolean.valueOf(Intrinsics.f(name, evdVar.a.g()) && Intrinsics.f(y69.c(do4VarC), evdVar));
            case 3:
                fw3 fw3Var2 = (fw3) obj;
                fw3Var2.getClass();
                return Boolean.valueOf(b0f.u(y69.j(fw3Var2)));
            case 4:
                fw3 fw3Var3 = (fw3) obj;
                fw3Var3.getClass();
                int i2 = cp3.l;
                gcw gcwVar = (gcw) fw3Var3;
                return Boolean.valueOf(zkh.A(gcwVar) && y69.b(gcwVar, new c1(gcwVar, (byte) 5)) != null);
            case 5:
                fw3 fw3Var4 = (fw3) obj;
                fw3Var4.getClass();
                if (zkh.A(fw3Var4)) {
                    int i3 = dp3.l;
                    if (tww.e.contains(fw3Var4.getName()) && (fw3VarB = y69.b(fw3Var4, f6.g)) != null && (strG = rzi.G(fw3VarB)) != null) {
                        if (tww.b.contains(strG)) {
                            qwwVar = qww.ONE_COLLECTION_PARAMETER;
                        } else {
                            qwwVar = ((sww) sjk.c(strG, tww.d)) == sww.NULL ? qww.OBJECT_PARAMETER_GENERIC : qww.OBJECT_PARAMETER_NON_GENERIC;
                        }
                    }
                    z2 = qwwVar != null;
                }
                return Boolean.valueOf(z2);
            case 6:
                e120 e120Var = (e120) obj;
                e120Var.getClass();
                return Boolean.valueOf(e120Var.c == x120.Trail);
            case 7:
                e120 e120Var2 = (e120) obj;
                e120Var2.getClass();
                return Long.valueOf(e120Var2.a);
            case 8:
                return Boolean.valueOf(obj instanceof TrailDetailsFragment);
            case 9:
                throw new IllegalStateException(rr4.j(obj, "Unknown screen "));
            case 10:
                return obj.toString();
            case 11:
                return obj.toString();
            case 12:
                return obj.toString();
            case 13:
                pmr pmrVar = (pmr) obj;
                pmrVar.getClass();
                return Integer.valueOf(pmrVar.e.size());
            case 14:
                gcw gcwVar2 = (gcw) obj;
                gcwVar2.getClass();
                return gcwVar2;
            case 15:
                ekr ekrVar = (ekr) obj;
                ekrVar.getClass();
                return ekrVar;
            case 16:
                cw3 cw3Var = (cw3) obj;
                cw3Var.getClass();
                return cw3Var;
            case 17:
                eh8 eh8Var = (eh8) obj;
                eh8Var.getClass();
                return Boolean.valueOf(eh8Var instanceof cw3);
            case 18:
                eh8 eh8Var2 = (eh8) obj;
                eh8Var2.getClass();
                return Boolean.valueOf(!(eh8Var2 instanceof n96));
            case 19:
                eh8 eh8Var3 = (eh8) obj;
                eh8Var3.getClass();
                List typeParameters = ((cw3) eh8Var3).getTypeParameters();
                typeParameters.getClass();
                return new rz4(typeParameters, (byte) 0);
            case 20:
                od10 od10Var2 = (od10) obj;
                od10Var2.getClass();
                do4 do4VarC2 = od10Var2.c0().C();
                return Boolean.valueOf(do4VarC2 != null && (do4VarC2 instanceof t310) && (((t310) do4VarC2).h() instanceof b89));
            case 21:
                od10 od10Var3 = (od10) obj;
                od10Var3.getClass();
                do4 do4VarC3 = od10Var3.c0().C();
                if (do4VarC3 == null || (!(do4VarC3 instanceof b89) && !(do4VarC3 instanceof t310))) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 22:
                fgh fghVar = (fgh) obj;
                evd evdVar2 = xa20.a;
                fghVar.getClass();
                return xa20.s(fghVar);
            case 23:
                f76 f76Var = (f76) obj;
                f76Var.getClass();
                lng lngVar = f76Var.e;
                g76 g76Var = f76Var.c;
                lng.y(lngVar, g76Var.d, 0.0f, 6);
                i550.r(f76Var.f, g76Var.e, 0.0f, 6);
                return Unit.a;
            case 24:
                f76 f76Var2 = (f76) obj;
                f76Var2.getClass();
                lng lngVar2 = f76Var2.e;
                g76 g76Var2 = f76Var2.c;
                lng.y(lngVar2, g76Var2.d, 0.0f, 6);
                i550.r(f76Var2.d, g76Var2.c, 0.0f, 6);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return obj.toString();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return obj.toString();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return obj.toString();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                throw new IllegalStateException(rr4.j(obj, "Unknown screen "));
            default:
                ((bnh) obj).getClass();
                return null;
        }
    }

    public /* synthetic */ hbw(byte b) {
        this.b = b;
    }
}
