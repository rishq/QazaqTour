package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.mapbox.geojson.Point;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gsj implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gsj(hsj hsjVar) {
        this.b = (byte) 0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.F0(-1979198869);
                    wceVar.w(false);
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1005977259, wceVar, new zrd(l7l.b, (byte) 19)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Boolean) obj2).booleanValue();
                ((Point) obj).getClass();
                return Unit.a;
            case 2:
                ((Boolean) obj2).booleanValue();
                ((Point) obj).getClass();
                return Unit.a;
            case 3:
                ((FeaturesetFeature) obj).getClass();
                ((InteractionContext) obj2).getClass();
                return Unit.a;
            case 4:
                ((tth) obj).getClass();
                ((List) obj2).getClass();
                return Unit.a;
            case 5:
                r3c r3cVar = (r3c) obj;
                r3c r3cVar2 = (r3c) obj2;
                r3cVar.getClass();
                r3cVar2.getClass();
                if (Intrinsics.f(r3cVar.k, r3cVar2.k) && r3cVar.i == r3cVar2.i && r3cVar.j == r3cVar2.j) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                MapOptionsConfirmationDialogFragment mapOptionsConfirmationDialogFragment = (MapOptionsConfirmationDialogFragment) obj;
                y yVar = (y) obj2;
                mapOptionsConfirmationDialogFragment.getClass();
                yVar.getClass();
                mapOptionsConfirmationDialogFragment.b0(yVar, "MapOptionsConfirmationDialogFragment");
                return Unit.a;
            case 7:
                ((Integer) obj2).intValue();
                ((vie) obj).getClass();
                return Unit.a;
            case 8:
                ((Boolean) obj2).booleanValue();
                ((String) obj).getClass();
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                cpk.c((rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                iaj.o((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                gfj.J((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                gfj.I((rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                gfj.H((rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                o7l o7lVar = (o7l) obj;
                o7lVar.getClass();
                return phw.r(o7lVar, ((fp9) obj2).b);
            case 15:
                return (e6l) ((nqw) ((d6l) obj2).b.g).getValue();
            case 16:
                ((Integer) obj2).getClass();
                return new ei6(bpa.f(uq50.b0(1600.0f, 4, null), 2), new w1b(new rp00((k9c) null, (miw) null, (ah4) null, new ytu(0.7f, fo00.b, uq50.b0(400.0f, 5, null)), (LinkedHashMap) null, 119)));
            case 17:
                return ((dol) obj2).g();
            case 18:
                ((Integer) obj2).getClass();
                isi.b((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                isi.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ggz ggzVar = (ggz) obj;
                ggz ggzVar2 = (ggz) obj2;
                if (ggzVar != null && ggzVar2 != null && Intrinsics.f(ggzVar.getUid(), ggzVar2.getUid())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 21:
                o7l o7lVar2 = (o7l) obj;
                Function0 function0 = (Function0) obj2;
                o7lVar2.getClass();
                function0.getClass();
                return owx.a(o7lVar2, Unit.a, new v80(function0, (byte) 3));
            case 22:
                ((Integer) obj2).getClass();
                bgm.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                return Boolean.valueOf(((b1l) obj) == ((b1l) obj2));
            case 24:
                ((Integer) obj2).getClass();
                fzm.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                s9j.c((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                baj.l((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                mcj.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                gfj.u((rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                gfj.c((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ gsj(int i, byte b) {
        this.b = b;
    }

    public /* synthetic */ gsj(byte b) {
        this.b = b;
    }
}
