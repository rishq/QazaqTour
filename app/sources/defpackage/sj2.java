package defpackage;

import android.net.Uri;
import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sj2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dol c;

    public /* synthetic */ sj2(dol dolVar, byte b) {
        this.b = b;
        this.c = dolVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws UnsupportedEncodingException {
        byte b = this.b;
        dol dolVar = this.c;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                enl enlVarK = dolVar.b.k();
                String strH = enlVarK != null ? enlVarK.c.h() : null;
                if (strH == null) {
                    strH = "";
                }
                dolVar.b.E(strH, true, zBooleanValue);
                return Unit.a;
            case 1:
                o6b o6bVar = (o6b) obj;
                o6bVar.getClass();
                dol.c(dolVar, o6bVar, null, 6);
                return Unit.a;
            case 2:
                CameraEntryPoint cameraEntryPoint = (CameraEntryPoint) obj;
                cameraEntryPoint.getClass();
                dolVar.b(new mwn(cameraEntryPoint), x4h.F);
                return Unit.a;
            case 3:
                long j = ((gz1) obj).a;
                dolVar.getClass();
                dol.d(dolVar, c.q("ar-finder-poi-details-screen?key_poi_id={key_poi_id}", "{key_poi_id}", String.valueOf(j), false), null, 6);
                return Unit.a;
            case 4:
                Uri uri = (Uri) obj;
                uri.getClass();
                dolVar.getClass();
                dol.d(dolVar, "landmark-lens-share-screen/" + URLEncoder.encode(uri.toString(), "UTF-8"), null, 6);
                return Unit.a;
            case 5:
                gqf gqfVar = (gqf) obj;
                gqfVar.getClass();
                String strC = gqfVar.c();
                strC.getClass();
                String strEncode = URLEncoder.encode(strC, Charsets.UTF_8.name());
                strEncode.getClass();
                dol.d(dolVar, c.q("section_photos_destination?SectionphotoCursorArg={SectionphotoCursorArg}", "{SectionphotoCursorArg}", strEncode, false), null, 6);
                return Unit.a;
            case 6:
                gqf gqfVar2 = (gqf) obj;
                gqfVar2.getClass();
                if (gqfVar2 instanceof eqf) {
                    dqf dqfVar = ((eqf) gqfVar2).f;
                    dol.d(dolVar, zti.z(dqfVar.a, dqfVar.d, 0, dqfVar.b, dqfVar.c), null, 6);
                } else if (!(gqfVar2 instanceof fqf)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 7:
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                gh5 gh5Var = new gh5(true, -581681758, new zf(dolVar, (byte) 9));
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(a2z.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                uq50.s(vnlVar, uosVar.b(z1z.class), aaaVar, y9aVar, null, null, null, null, p9q.e);
                return Unit.a;
            case 8:
                ww8 ww8Var = (ww8) obj;
                ww8Var.getClass();
                dol.c(dolVar, new z1z(ww8Var.getId()), null, 6);
                return Unit.a;
            default:
                mvm mvmVar = (mvm) obj;
                mvmVar.getClass();
                dol.c(dolVar, mvmVar, null, 6);
                return Unit.a;
        }
    }
}
