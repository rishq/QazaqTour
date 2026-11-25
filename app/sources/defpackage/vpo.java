package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vpo implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ vpo(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(hqo.a, (byte) 0);
            case 1:
                return new a52(new a52(fcd.a, (byte) 0), (byte) 0);
            case 2:
                return new a52(zpo.Companion.serializer(), (byte) 0);
            case 3:
                return nie.v("com.qazaqtour.overlays.data.model.OverlaysMetadataResponse.OverlaysMetadataResponseItem.Type", fqo.values(), new String[]{"temperature", "precipitation_intensity", "snow_depth", "heatmap", "surface_type"}, new Annotation[][]{null, null, null, null, null});
            case 4:
                return new a52(o9h.a, (byte) 0);
            case 5:
                return new a52(ld.a, (byte) 0);
            case 6:
                return i2p.Companion.serializer();
            case 7:
                return new a52(cib.a, (byte) 0);
            case 8:
                return new mgn("com.qazaqtour.shared.page.ui.data.dto.PageUiSectionDto.Unknown", qxo.INSTANCE, new Annotation[]{new kb0((byte) 4)});
            case 9:
                return Long.valueOf(UUID.randomUUID().getLeastSignificantBits());
            case 10:
                List listC = a.c(new oo00(0, y9a.b));
                e1j e1jVar = e1j.f;
                listC.getClass();
                e1jVar.getClass();
                return new nso(h1j.REFRESH, listC, 0, 0, e1jVar, null);
            case 11:
                return nie.v("com.qazaqtour.shared.page.ui.data.dto.ParagraphColorDto", i2p.values(), new String[]{"primary", "secondary"}, new Annotation[][]{null, null});
            case 12:
                int i = ParkActivity.L;
                return Unit.a;
            case 13:
                return 1000;
            case 14:
                return b.d(Boolean.FALSE, vlf.t);
            case 15:
                return new q8p(r7p.a);
            case 16:
                return o8p.a;
            case 17:
                return new q8p(q7p.a);
            case 18:
                return Unit.a;
            case 19:
                return b.d(Boolean.FALSE, vlf.t);
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return new a52(wkp.a, (byte) 0);
            case 23:
                return new a52(ojj.a, (byte) 0);
            case 24:
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(gdx.a, (byte) 0);
            default:
                return b.d(Boolean.FALSE, vlf.t);
        }
    }
}
