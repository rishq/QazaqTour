package defpackage;

import android.graphics.Bitmap;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import io.ktor.http.RangesSpecifier;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jtr implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ jtr(xme xmeVar) {
        this.b = (byte) 25;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        String localPath;
        boolean z = true;
        switch (this.b) {
            case 0:
                ddw ddwVar = (ddw) obj;
                ddwVar.getClass();
                return ddwVar;
            case 1:
                return new pur(((Float) obj).floatValue());
            case 2:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.o(mivVar);
                return Unit.a;
            case 3:
                return Boolean.valueOf(RangesSpecifier.isValid$lambda$1((String) obj));
            case 4:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.g(m0iVar, 5, null, cb60.e, 6);
                return Unit.a;
            case 5:
                Map map = (Map) obj;
                map.getClass();
                return sjk.m(map);
            case 6:
                yzr yzrVar = (yzr) obj;
                yzrVar.getClass();
                List<f0s> connections = yzrVar.getConnections();
                ArrayList arrayList = new ArrayList(jz4.q(10, connections));
                Iterator<T> it = connections.iterator();
                while (it.hasNext()) {
                    arrayList.add(((f0s) it.next()).getConnection());
                }
                return new e56(yzrVar.getPageInfo(), arrayList, yzrVar.getLinks(), null, 8, null);
            case 7:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 3, uq50.o0(400, 0, null, 6));
            case 8:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.g(qc1Var2, 2, uq50.o0(400, 0, null, 6));
            case 9:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 10:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "screen"), new cj8("recorder"));
                zi8Var.c(new cj8("screen"), new cj8("recorder"), new cj8("route-directions"));
                zi8Var.c(new cj8("screen"), new cj8("recorder"), new cj8("audio-alerts"));
                return Unit.a;
            case 11:
                si8 si8Var = (si8) obj;
                si8Var.getClass();
                wra entries = t7s.getEntries();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, entries));
                Iterator<E> it2 = entries.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ii8) ((Enum) it2.next())).getValue());
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                si8Var.a("action", "Recorder action: 'start' to auto-start recording, 'pause' to open paused", si8.b((String[]) Arrays.copyOf(strArr, strArr.length)));
                si8Var.a("trailID", "Trail ID to preload in the recorder", ni8.a);
                wq60.n(si8Var);
                return Unit.a;
            case 12:
                wc5 wc5Var = (wc5) obj;
                int i2 = RecordingDetailActivity.B1;
                wc5Var.getClass();
                return xc5.c(wc5Var);
            case 13:
                int i3 = RecordingDetailActivity.B1;
                y.b("RecordingDetailActivity", "failed to update map to server", (Throwable) obj);
                return Unit.a;
            case 14:
                Integer num = (Integer) obj;
                num.intValue();
                int i4 = RecordingDetailActivity.B1;
                return num;
            case 15:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str.substring(1));
                return sb.toString();
            case 16:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                return Boolean.valueOf(hzg.J(Long.valueOf(b40Var.getRemoteId())));
            case 17:
                ngs ngsVar = (ngs) obj;
                ngsVar.getClass();
                return ngsVar.d;
            case 18:
                ngs ngsVar2 = (ngs) obj;
                ngsVar2.getClass();
                a aVar = ngsVar2.f;
                aVar.getClass();
                a.b bVar = a.Companion;
                if (Intrinsics.f(aVar, bVar.getPUBLIC())) {
                    i = R.string.privacy_preference_level_public;
                } else if (Intrinsics.f(aVar, bVar.getFOLLOWERS_ONLY())) {
                    i = R.string.privacy_preference_level_followers_only;
                } else if (Intrinsics.f(aVar, bVar.getONLY_ME())) {
                    i = R.string.privacy_preference_level_private;
                } else if (Intrinsics.f(aVar, bVar.getOFF())) {
                    i = R.string.privacy_preference_level_no;
                } else if (Intrinsics.f(aVar, bVar.getON())) {
                    i = R.string.privacy_preference_level_yes;
                } else {
                    i = Intrinsics.f(aVar, a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                }
                return Integer.valueOf(i);
            case 19:
                ngs ngsVar3 = (ngs) obj;
                ngsVar3.getClass();
                return Integer.valueOf(ngsVar3.e ? 0 : 4);
            case 20:
                ngs ngsVar4 = (ngs) obj;
                ngsVar4.getClass();
                return Integer.valueOf(doy.c(ngsVar4.g));
            case 21:
                ngs ngsVar5 = (ngs) obj;
                ngsVar5.getClass();
                return Integer.valueOf(doy.c(ngsVar5.h));
            case 22:
                ngs ngsVar6 = (ngs) obj;
                ngsVar6.getClass();
                return ngsVar6.a;
            case 23:
                y.b("RecordingEditFragment", "Error setting highlight photo", (Throwable) obj);
                return Unit.a;
            case 24:
                List list = (List) obj;
                list.getClass();
                return iym.N(list, true);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                List<pgs> list2 = (List) obj;
                StringBuilder sb2 = new StringBuilder("    <trkseg>\n");
                list2.getClass();
                for (pgs pgsVar : list2) {
                    double d = pgsVar.a;
                    double d2 = pgsVar.b;
                    double d3 = pgsVar.c;
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(pgsVar.d);
                    StringBuilder sbT = rr4.t("\n            <trkpt lat=\"", d, "\" lon=\"");
                    sbT.append(d2);
                    jg3.o(sbT, "\">\n                <ele>", d3, "</ele>\n                <time>");
                    sbT.append(instantOfEpochMilli);
                    sbT.append("</time>\n            </trkpt>\n        ");
                    sb2.append(ndx.d(sbT.toString()));
                    sb2.append('\n');
                }
                sb2.append("    </trkseg>\n");
                return sb2.toString();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                List list3 = (List) obj;
                list3.getClass();
                List<a8k> list4 = list3;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                for (a8k a8kVar : list4) {
                    Long lValueOf = Long.valueOf(a8kVar.getLocalId());
                    pd00 trailPhoto = a8kVar.getTrailPhoto();
                    if (trailPhoto == null || (localPath = trailPhoto.getLocalPath()) == null) {
                        localPath = "";
                    }
                    arrayList3.add(new nt(lValueOf, localPath, z, 8));
                }
                return arrayList3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                return b40Var2.getMapPhotos();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                List list5 = (List) obj;
                list5.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list5) {
                    a8k a8kVar2 = (a8k) obj2;
                    if (a8kVar2.getTrailPhoto() != null) {
                        pd00 trailPhoto2 = a8kVar2.getTrailPhoto();
                        trailPhoto2.getClass();
                        if (mbj.h0(trailPhoto2.getLocalPath())) {
                            arrayList4.add(obj2);
                        }
                    }
                }
                return arrayList4;
            default:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                return new kyi(bitmap);
        }
    }

    public /* synthetic */ jtr(byte b) {
        this.b = b;
    }
}
