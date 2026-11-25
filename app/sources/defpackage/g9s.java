package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g9s implements x3e, nyq, ryd, ga3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g9s(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                int i = RecordingDetailActivity.B1;
                obj.getClass();
                return (a8k) ((f9s) obj2).invoke(obj);
            case 1:
                int i2 = RecordingDetailActivity.B1;
                obj.getClass();
                return (xd5) ((e9s) obj2).invoke(obj);
            case 2:
                cv5 cv5Var = RecordingDetailFragment.P;
                obj.getClass();
                return (njn) ((zas) obj2).invoke(obj);
            case 3:
            case 12:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                obj.getClass();
                return (Long) ((ais) obj2).invoke(obj);
            case 4:
                int i3 = RecordingEditActivity.A;
                obj.getClass();
                return (njn) ((yyq) obj2).invoke(obj);
            case 5:
                int i4 = RecordingEditActivity.A;
                obj.getClass();
                return (a8k) ((f9s) obj2).invoke(obj);
            case 6:
                int i5 = RecordingEditActivity.A;
                obj.getClass();
                return (xd5) ((jfs) obj2).invoke(obj);
            case 7:
                int i6 = RecordingEditActivity.A;
                obj.getClass();
                return (njn) ((jfs) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (lgw) ((dhs) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (List) ((jtr) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (List) ((jtr) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (List) ((jtr) obj2).invoke(obj);
            case 13:
                obj.getClass();
                return (qyi) ((jtr) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (List) ((ais) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (lgw) ((xhs) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (njn) ((xhs) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (njn) ((xhs) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (ipr) ((xhs) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (njn) ((xhs) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (cis) ((ais) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (Integer) ((ucr) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (lgw) ((ua5) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (lgw) ((xhs) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (lgw) ((yyq) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return (List) ((voi) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                obj.getClass();
                return (a8k) ((f9s) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (lgw) ((xhs) obj2).invoke(obj);
        }
    }

    @Override // defpackage.ryd
    public void d(Bundle bundle, String str) {
        RecordingShareFragment recordingShareFragment = (RecordingShareFragment) this.c;
        bundle.getClass();
        Serializable serializable = bundle.getSerializable("privacy_preference_result");
        r6r r6rVar = serializable instanceof r6r ? (r6r) serializable : null;
        if (r6rVar != null) {
            recordingShareFragment.y.g(r6rVar.c);
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        jtr jtrVar = (jtr) this.c;
        obj.getClass();
        return ((Boolean) jtrVar.invoke(obj)).booleanValue();
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        wwp wwpVar = (wwp) this.c;
        obj.getClass();
        obj2.getClass();
        return (Boolean) wwpVar.invoke(obj, obj2);
    }
}
