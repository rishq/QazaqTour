package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import com.alltrails.model.rpc.response.PhotoCollectionResponse;
import com.mapbox.common.MapboxServices;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v3q implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ v3q(n39 n39Var) {
        this.b = (byte) 10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                o4q o4qVar = (o4q) obj;
                o4qVar.getClass();
                return Long.valueOf(o4qVar.a);
            case 1:
                ((Bitmap) obj).getClass();
                return Unit.a;
            case 2:
                ((Integer) obj).getClass();
                return -300;
            case 3:
                ((Integer) obj).getClass();
                return Boolean.TRUE;
            case 4:
                return new a9q(((Long) obj).longValue());
            case 5:
                m8q m8qVar = (m8q) obj;
                m8qVar.getClass();
                return Long.valueOf(m8qVar.c);
            case 6:
                PhotoCollectionResponse photoCollectionResponse = (PhotoCollectionResponse) obj;
                photoCollectionResponse.getClass();
                return photoCollectionResponse.getPhotos();
            case 7:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.p;
                Unit unit = Unit.a;
                mivVar.d(livVar, unit);
                return unit;
            case 8:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                dgh[] dghVarArr2 = jiv.a;
                liv livVar2 = hiv.p;
                Unit unit2 = Unit.a;
                mivVar2.d(livVar2, unit2);
                return unit2;
            case 9:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "screen"), new cj8("plan"));
                cj8 cj8Var = new cj8("screen");
                cj8 cj8Var2 = new cj8("plan");
                List listJ = iz4.j(MapboxServices.MAPS, "favorites", "lists");
                listJ.getClass();
                zi8Var.c(cj8Var, cj8Var2, new hj8("tab_key", listJ));
                cj8 cj8Var3 = new cj8("screen");
                List listC = a.c("favorites");
                listC.getClass();
                zi8Var.c(cj8Var3, new hj8("tab_key", listC));
                return Unit.a;
            case 10:
                throw jwo.i(obj);
            case 11:
                ((View) obj).getClass();
                return Unit.a;
            case 12:
                ((View) obj).getClass();
                return Unit.a;
            case 13:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(180.0f);
                return Unit.a;
            case 14:
                ilq ilqVar = (ilq) obj;
                ilqVar.getClass();
                return Long.valueOf(ilqVar.a);
            case 15:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 16:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 19:
                ((String) obj).getClass();
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 22:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 23:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.e("key_index");
                y4cVar.g(5L);
                return Unit.a;
            case 24:
                y4c y4cVar2 = (y4c) obj;
                y4cVar2.getClass();
                y4cVar2.e("key_index");
                y4cVar2.g(6L);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                y4c y4cVar3 = (y4c) obj;
                y4cVar3.getClass();
                y4cVar3.e("key_index");
                y4cVar3.g(3L);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y4c y4cVar4 = (y4c) obj;
                y4cVar4.getClass();
                y4cVar4.e(p9d.Selected.getKey());
                y4cVar4.j(true);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Bitmap) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.i(mivVar3);
                return Unit.a;
            default:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.i(mivVar4);
                return Unit.a;
        }
    }

    public /* synthetic */ v3q(byte b) {
        this.b = b;
    }
}
