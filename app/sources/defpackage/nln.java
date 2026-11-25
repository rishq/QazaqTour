package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.mapbox.bindgen.Value;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nln implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ nln(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 2;
        String str = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, str);
                return Unit.a;
            case 1:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.g(mivVar2, str);
                return Unit.a;
            case 2:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.d;
                dgh dghVar = jiv.a[2];
                mivVar3.d(livVar, str);
                return Unit.a;
            case 3:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.g(mivVar4, str);
                return Unit.a;
            case 4:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.g(mivVar5, str);
                return Unit.a;
            case 5:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.g(mivVar6, str);
                return Unit.a;
            case 6:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, sao.c, 3);
                m0i.e(m0iVar, null, null, new gh5(true, 1555996951, new e4b(str, b2)), 3);
                return Unit.a;
            case 7:
                miv mivVar7 = (miv) obj;
                mivVar7.getClass();
                str.getClass();
                jiv.g(mivVar7, str);
                return Unit.a;
            case 8:
                miv mivVar8 = (miv) obj;
                mivVar8.getClass();
                jiv.g(mivVar8, str);
                return Unit.a;
            case 9:
                wxr wxrVar = (wxr) obj;
                wxrVar.getClass();
                ((nqw) wxrVar.n).setValue(new cdx(str));
                ((nqw) wxrVar.r).setValue(new ujj(256L));
                ((nqw) wxrVar.p).setValue(new ujj(0L));
                ((nqw) wxrVar.q).setValue(new ujj(11L));
                ((nqw) wxrVar.v).setValue(new ujj(0L));
                return Unit.a;
            case 10:
                oxr oxrVar = (oxr) obj;
                oxrVar.getClass();
                List listC = a.c(str);
                listC.getClass();
                j0f j0fVar = new j0f(listC);
                Unit unit = Unit.a;
                Iterator it = new tu9(j0fVar.a).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str2 = (String) entry.getKey();
                    oxrVar.b.put(str2, new skr(str2, (Value) entry.getValue()));
                }
                oxrVar.e();
                oxrVar.c();
                oxrVar.b(11L);
                oxrVar.d();
                return Unit.a;
            case 11:
                miv mivVar9 = (miv) obj;
                mivVar9.getClass();
                jiv.g(mivVar9, str);
                return Unit.a;
            case 12:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putString("io.embrace.javascript.patch", str);
                return Unit.a;
            case 13:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.putString("io.embrace.reactnative.version", str);
                return Unit.a;
            case 14:
                bih bihVar3 = (bih) obj;
                bihVar3.getClass();
                bihVar3.putString("io.embrace.reactnative.sdk.version", str);
                return Unit.a;
            case 15:
                b40 b40Var = (b40) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                b40Var.getClass();
                List<abz> tracks = b40Var.getTracks();
                if (!(tracks instanceof Collection) || !tracks.isEmpty()) {
                    Iterator<T> it2 = tracks.iterator();
                    while (it2.hasNext()) {
                        List<lci> lineTimedSegments = ((abz) it2.next()).getLineTimedSegments();
                        lineTimedSegments.getClass();
                        List<lci> list = lineTimedSegments;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it3 = list.iterator();
                            while (it3.hasNext()) {
                                if (((lci) it3.next()).getPolyline() != null) {
                                    b40Var.setTrailId(-1L);
                                }
                            }
                        }
                    }
                }
                b40Var.setName(str);
                return b40Var;
            case 16:
                bih bihVar4 = (bih) obj;
                bihVar4.getClass();
                bihVar4.putString("io.embrace.jsbundle.url", str);
                return Unit.a;
            case 17:
                miv mivVar10 = (miv) obj;
                mivVar10.getClass();
                jiv.g(mivVar10, str);
                return Unit.a;
            case 18:
                miv mivVar11 = (miv) obj;
                mivVar11.getClass();
                jiv.g(mivVar11, str);
                return Unit.a;
            case 19:
                miv mivVar12 = (miv) obj;
                mivVar12.getClass();
                jiv.g(mivVar12, str);
                return Unit.a;
            case 20:
                miv mivVar13 = (miv) obj;
                mivVar13.getClass();
                jiv.g(mivVar13, str);
                jiv.k(mivVar13, 0);
                return Unit.a;
            case 21:
                miv mivVar14 = (miv) obj;
                mivVar14.getClass();
                jiv.g(mivVar14, str);
                return Unit.a;
            case 22:
                miv mivVar15 = (miv) obj;
                mivVar15.getClass();
                jiv.g(mivVar15, str);
                return Unit.a;
            case 23:
                wxr wxrVar2 = (wxr) obj;
                wxrVar2.getClass();
                ((nqw) wxrVar2.n).setValue(new cdx(str));
                ((nqw) wxrVar2.r).setValue(new ujj(256L));
                ((nqw) wxrVar2.p).setValue(new ujj(8L));
                ((nqw) wxrVar2.q).setValue(new ujj(19L));
                ((nqw) wxrVar2.v).setValue(new ujj(0L));
                return Unit.a;
            case 24:
                wxr wxrVar3 = (wxr) obj;
                wxrVar3.getClass();
                ((nqw) wxrVar3.n).setValue(new cdx(str));
                ((nqw) wxrVar3.r).setValue(new ujj(256L));
                ((nqw) wxrVar3.p).setValue(new ujj(0L));
                ((nqw) wxrVar3.q).setValue(new ujj(11L));
                ((nqw) wxrVar3.v).setValue(new ujj(0L));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                oxr oxrVar2 = (oxr) obj;
                oxrVar2.getClass();
                List listC2 = a.c(str);
                listC2.getClass();
                j0f j0fVar2 = new j0f(listC2);
                Unit unit2 = Unit.a;
                Iterator it4 = new tu9(j0fVar2.a).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it4.next();
                    String str3 = (String) entry2.getKey();
                    oxrVar2.b.put(str3, new skr(str3, (Value) entry2.getValue()));
                }
                oxrVar2.e();
                oxrVar2.c();
                oxrVar2.b(11L);
                oxrVar2.d();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar16 = (miv) obj;
                mivVar16.getClass();
                jiv.g(mivVar16, str);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String str4 = (String) obj;
                str4.getClass();
                if (StringsKt.T(str4)) {
                    return str4.length() < str.length() ? str : str4;
                }
                return str.concat(str4);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                miv mivVar17 = (miv) obj;
                mivVar17.getClass();
                jiv.g(mivVar17, str);
                return Unit.a;
            default:
                miv mivVar18 = (miv) obj;
                mivVar18.getClass();
                jiv.g(mivVar18, str);
                return Unit.a;
        }
    }
}
