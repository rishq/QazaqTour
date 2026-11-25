package defpackage;

import android.content.Context;
import android.location.Location;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bek implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bek(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                wu9 wu9Var = new wu9(wu9.o(2, ((wu9) obj).b));
                wu9 wu9Var2 = new wu9(dek.a);
                return wu9Var.compareTo(wu9Var2) > 0 ? wu9Var2 : wu9Var;
            case 1:
                ((Throwable) obj).getClass();
                return b40.NONE;
            case 2:
                khy khyVar = (khy) obj;
                khyVar.getClass();
                ((nqw) khyVar.b).setValue(new rl9(1.0d));
                return Unit.a;
            case 3:
                ((Set) obj).getClass();
                return Unit.a;
            case 4:
                ((x8k) obj).getClass();
                return Unit.a;
            case 5:
                ((Set) obj).getClass();
                return Unit.a;
            case 6:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.c(0.75f);
                return Unit.a;
            case 7:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.c(0.5f);
                return Unit.a;
            case 8:
                ((Set) obj).getClass();
                return Unit.a;
            case 9:
                Location location = (Location) obj;
                return new Pair(Integer.valueOf((int) (location.getLatitude() * 50000.0d)), Integer.valueOf((int) (location.getLongitude() * 50000.0d)));
            case 10:
                ((x8k) obj).getClass();
                return Unit.a;
            case 11:
                ((Set) obj).getClass();
                return Unit.a;
            case 12:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                z8hVar.d = true;
                return Unit.a;
            case 13:
                return ((ws10) obj).f();
            case 14:
                return ((ws10) obj).l();
            case 15:
                return ((ws10) obj).j();
            case 16:
                ((dok) obj).getClass();
                return Unit.a;
            case 17:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "members"), new dj8("memberId"), new cj8("custom-routes"));
                zi8Var.c(new cj8("members"), new ej8("memberSlug"), new cj8("custom-routes"));
                zi8Var.d(new cj8("members"), new dj8("memberId"), new cj8("custom-routes"));
                zi8Var.d(new cj8("members"), new ej8("memberSlug"), new cj8("custom-routes"));
                cj8 cj8Var = new cj8("members");
                dj8 dj8Var = new dj8("memberId");
                cj8 cj8Var2 = new cj8("custom-routes");
                gj8 gj8Var = gj8.a;
                zi8Var.d(gj8Var, cj8Var, dj8Var, cj8Var2);
                zi8Var.d(gj8Var, new cj8("members"), new ej8("memberSlug"), new cj8("custom-routes"));
                return Unit.a;
            case 18:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.f();
                mfyVar.e();
                return mfyVar;
            case 19:
                ((Set) obj).getClass();
                return Unit.a;
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 22:
                Context context = (Context) obj;
                context.getClass();
                fij fijVar = new fij(context);
                fijVar.setLogoEnabled(true);
                return fijVar;
            case 23:
                ((Integer) obj).getClass();
                return Unit.a;
            case 24:
                return Float.valueOf(((Float) obj).floatValue() * 0.5f);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((bge) obj).getSerializedName();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Boolean.TRUE;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                z8h z8hVar2 = (z8h) obj;
                z8hVar2.getClass();
                z8hVar2.l = true;
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                z8h z8hVar3 = (z8h) obj;
                z8hVar3.getClass();
                z8hVar3.l = true;
                return Unit.a;
            default:
                np10 np10Var = (np10) obj;
                np10Var.getClass();
                return np10.a(np10Var, null, false, 61);
        }
    }
}
