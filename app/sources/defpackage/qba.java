package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.apiclient.EndpointUserPhotosByUuid;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qba implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qba(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(tba.a, (byte) 0);
            case 1:
                return new a52(ojj.a, (byte) 0);
            case 2:
                return new a52(dah.a, (byte) 0);
            case 3:
                return new a52(gdx.a, (byte) 0);
            case 4:
                return new a52(gdx.a, (byte) 0);
            case 5:
                return new a52(gdx.a, (byte) 0);
            case 6:
                return new a52(cfa.a, (byte) 0);
            case 7:
                return smx.Companion.serializer();
            case 8:
                return new a52(gj1.a, (byte) 0);
            case 9:
                return wha.Companion.serializer();
            case 10:
                return nie.v("com.qazaqtour.infra.network.service.video.EndpointPostVideoDirectUpload.Request.ResourceType", wha.values(), new String[]{"guide", b40.PRESENTATION_TYPE_MAP, "review"}, new Annotation[][]{null, null, null});
            case 11:
                return new ydi(gdx.a, eia.a);
            case 12:
                return new a52(dah.a, (byte) 0);
            case 13:
                return new a52(gdx.a, (byte) 0);
            case 14:
                return new a52(pia.a, (byte) 0);
            case 15:
                return new a52(kyb.a, (byte) 0);
            case 16:
                return lj1.Companion.serializer();
            case 17:
                return jj1.Companion.serializer();
            case 18:
                return new a52(oka.a, (byte) 0);
            case 19:
                return new a52(uka.a, (byte) 0);
            case 20:
                return new a52(ala.a, (byte) 0);
            case 21:
                return new a52(dla.a, (byte) 0);
            case 22:
                return new a52(tna.a, (byte) 0);
            case 23:
                return EndpointUserPhotosByUuid.Response._childSerializers$_anonymous_();
            case 24:
                return new a52(gdx.a, (byte) 1);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(uya.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(swa.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return b.d(Boolean.FALSE, vlf.t);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(vc20.a, (byte) 0);
            default:
                return Unit.a;
        }
    }
}
