package defpackage;

import android.location.Location;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.ExploreOfflineDialog;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b7a implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ b7a(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = true;
        switch (this.b) {
            case 0:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.a = true;
                z8hVar.b = false;
                z8hVar.c = true;
                return Unit.a;
            case 1:
                ((g7a) obj).getClass();
                f7a f7aVar = new f7a();
                f7aVar.a = 0L;
                f7aVar.b = 0;
                f7aVar.c = -1L;
                f7aVar.d = -1L;
                return f7aVar;
            case 2:
                nh60 nh60Var = ((r7a) obj).b;
                if (!(nh60Var instanceof p7a) && !(nh60Var instanceof o7a)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ((twh) obj).getClass();
                return new d5f(pjf.m(twh.b));
            case 4:
                z8h z8hVar2 = (z8h) obj;
                z8hVar2.getClass();
                z8hVar2.g = true;
                return Unit.a;
            case 5:
                ayx ayxVar = (ayx) obj;
                ayxVar.getClass();
                ayxVar.l("{marker_image}");
                ayxVar.j(r7g.b);
                ayxVar.i(true);
                y4c y4cVar = new y4c("==");
                y4cVar.e("endpoint_visible");
                y4cVar.j(true);
                Unit unit = Unit.a;
                ayxVar.h(y4cVar.c());
                return ayxVar;
            case 6:
                ((eny) obj).getClass();
                return Unit.a;
            case 7:
                ((p5b) obj).getClass();
                return Unit.a;
            case 8:
                ((p5b) obj).getClass();
                return Unit.a;
            case 9:
                ((p5b) obj).getClass();
                return Unit.a;
            case 10:
                ((p5b) obj).getClass();
                return Unit.a;
            case 11:
                z8h z8hVar3 = (z8h) obj;
                z8hVar3.getClass();
                z8hVar3.e = true;
                return Unit.a;
            case 12:
                z8h z8hVar4 = (z8h) obj;
                z8hVar4.getClass();
                z8hVar4.c = true;
                return Unit.a;
            case 13:
                Location location = (Location) obj;
                location.getClass();
                if (location.getLongitude() == 0.0d && location.getLatitude() == 0.0d) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 14:
                dgh[] dghVarArr = ExploreFragment.O;
                return Unit.a;
            case 15:
                zfb zfbVar = (zfb) obj;
                zfbVar.getClass();
                return zfbVar.e;
            case 16:
                zfb zfbVar2 = (zfb) obj;
                zfbVar2.getClass();
                return zfbVar2.b;
            case 17:
                zfb zfbVar3 = (zfb) obj;
                zfbVar3.getClass();
                return zfbVar3.d;
            case 18:
                zfb zfbVar4 = (zfb) obj;
                zfbVar4.getClass();
                return zfbVar4.d;
            case 19:
                zfb zfbVar5 = (zfb) obj;
                zfbVar5.getClass();
                return zfbVar5.a;
            case 20:
                zfb zfbVar6 = (zfb) obj;
                zfbVar6.getClass();
                return zfbVar6.e;
            case 21:
                ((ExploreOfflineDialog) obj).getClass();
                return Unit.a;
            case 22:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.g(qc1Var, 5, uq50.o0(400, 0, null, 6));
            case 23:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.f(qc1Var2, 4, uq50.o0(400, 0, null, 6));
            case 24:
                qc1 qc1Var3 = (qc1) obj;
                qc1Var3.getClass();
                return qc1.g(qc1Var3, 5, uq50.o0(400, 0, null, 6));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b = true;
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.b = true;
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                qc1 qc1Var4 = (qc1) obj;
                qc1Var4.getClass();
                return qc1.f(qc1Var4, 4, uq50.o0(400, 0, null, 6));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qc1 qc1Var5 = (qc1) obj;
                qc1Var5.getClass();
                return qc1.g(qc1Var5, 4, uq50.o0(400, 0, null, 6));
            default:
                qc1 qc1Var6 = (qc1) obj;
                qc1Var6.getClass();
                return qc1.f(qc1Var6, 5, uq50.o0(400, 0, null, 6));
        }
    }
}
