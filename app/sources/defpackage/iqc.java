package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import com.qazaqtour.qazaqtour.ui.navigator.GetDirectionsToTrailModalDialog;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.cio.HttpParserKt;
import java.io.OutputStreamWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iqc implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ iqc(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                u84.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                khg.l((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                mek mekVar = (mek) obj;
                irj irjVar = (irj) obj2;
                mekVar.getClass();
                irjVar.getClass();
                return mek.a(mekVar, irjVar, null, null, null, null, null, null, 126);
            case 3:
                mek mekVar2 = (mek) obj;
                guj gujVar = (guj) obj2;
                mekVar2.getClass();
                gujVar.getClass();
                return mek.a(mekVar2, null, gujVar, null, null, null, null, null, 125);
            case 4:
                mek mekVar3 = (mek) obj;
                qck qckVar = (qck) obj2;
                mekVar3.getClass();
                qckVar.getClass();
                return mek.a(mekVar3, null, null, qckVar, null, null, null, null, 123);
            case 5:
                mek mekVar4 = (mek) obj;
                gtj gtjVar = (gtj) obj2;
                mekVar4.getClass();
                gtjVar.getClass();
                return mek.a(mekVar4, null, null, null, gtjVar, null, null, null, 119);
            case 6:
                mek mekVar5 = (mek) obj;
                p7k p7kVar = (p7k) obj2;
                mekVar5.getClass();
                p7kVar.getClass();
                return mek.a(mekVar5, null, null, null, null, p7kVar, null, null, 111);
            case 7:
                mek mekVar6 = (mek) obj;
                l4k l4kVar = (l4k) obj2;
                mekVar6.getClass();
                l4kVar.getClass();
                return mek.a(mekVar6, null, null, null, null, null, l4kVar, null, 95);
            case 8:
                mek mekVar7 = (mek) obj;
                akw akwVar = (akw) obj2;
                mekVar7.getClass();
                akwVar.getClass();
                return mek.a(mekVar7, null, null, null, null, null, null, akwVar, 63);
            case 9:
                ((Integer) obj2).getClass();
                int i = ForYouActivity.M;
                ((qc1) obj).getClass();
                return new ei6(bpa.f(uq50.o0(700, 0, null, 6), 2), bpa.g(uq50.o0(700, 0, null, 6), 2));
            case 10:
                xtd xtdVar = (xtd) obj;
                wtd wtdVar = (wtd) obj2;
                xtdVar.getClass();
                wtdVar.getClass();
                return xtd.a(xtdVar, wtdVar, null, false, 6);
            case 11:
                xtd xtdVar2 = (xtd) obj;
                ncr ncrVar = (ncr) obj2;
                xtdVar2.getClass();
                ncrVar.getClass();
                return xtd.a(xtdVar2, null, ncrVar, false, 5);
            case 12:
                xtd xtdVar3 = (xtd) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                xtdVar3.getClass();
                return xtd.a(xtdVar3, null, null, zBooleanValue, 3);
            case 13:
                GetDirectionsToTrailModalDialog getDirectionsToTrailModalDialog = (GetDirectionsToTrailModalDialog) obj;
                y yVar = (y) obj2;
                getDirectionsToTrailModalDialog.getClass();
                yVar.getClass();
                if (!yVar.T()) {
                    getDirectionsToTrailModalDialog.b0(yVar, "GetDirectionsToTrailModalDialog");
                }
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                si3.r((rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((twh) obj).getClass();
                ((p5f) obj2).getClass();
                return new d5f(pjf.m(twh.b / 3));
            case 16:
                ((twh) obj).getClass();
                ((p5f) obj2).getClass();
                return new d5f(pjf.m(twh.b));
            case 17:
                ((Boolean) obj2).booleanValue();
                ((wt0) obj).getClass();
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                uf30.s((rk5) obj, p45.i0(7));
                return Unit.a;
            case 19:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                e250.v((rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                e250.b((rk5) obj, p45.i0(7));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                wq60.j((rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj).intValue();
                zff zffVar = (zff) obj2;
                zffVar.getClass();
                return Long.valueOf(zffVar.a);
            case 24:
                ((Integer) obj2).getClass();
                doj.s((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                mwr.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                OutputStreamWriter outputStreamWriter = (OutputStreamWriter) obj;
                ((Boolean) obj2).booleanValue();
                outputStreamWriter.getClass();
                return outputStreamWriter.toString();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(HttpParserKt.parseHttpMethod$lambda$1(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(HttpParserKt.parseVersion$lambda$3(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            default:
                return HttpRequestRetryConfig.modifyRequest$lambda$0((HttpRetryModifyRequestContext) obj, (HttpRequestBuilder) obj2);
        }
    }

    public /* synthetic */ iqc(int i, byte b) {
        this.b = b;
    }
}
