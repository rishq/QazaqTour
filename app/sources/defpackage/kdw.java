package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListFragment;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.userleap.internal.sessions.util.ViewRedactor;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kdw implements yzw, ah20, ViewRedactor, es30, y47, wl40, fs30, vo00, a350, b260, mb60 {
    public final /* synthetic */ byte b;

    public /* synthetic */ kdw(byte b) {
        this.b = b;
    }

    public static Intent j(Context context, ft00 ft00Var, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) TripAssistantActivity.class);
        if (ft00Var != null) {
            t8h t8hVar = u8h.d;
            try {
                intent.putExtra("TripAssistantAnalyticsContextKey", t8hVar.c(jq6.i0(t8hVar.b, tos.b(ft00.class)), ft00Var)).getClass();
            } catch (Exception unused) {
            }
        }
        if (str != null) {
            intent.putExtra("extra_task_id", str);
        }
        return intent;
    }

    public static TrackingSaveTrailSelectionListFragment k(long j, long j2) {
        TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = new TrackingSaveTrailSelectionListFragment();
        trackingSaveTrailSelectionListFragment.setArguments(ut3.X(new Pair("KEY_MAP_LOCAL_ID", Long.valueOf(j)), new Pair("KEY_TRAIL_REMOTE_ID", Long.valueOf(j2))));
        return trackingSaveTrailSelectionListFragment;
    }

    public static rz6 l(vey veyVar) {
        return new rz6(veyVar, true);
    }

    public static rz6 m(vey veyVar) {
        return new rz6(veyVar, false);
    }

    public static final void n(dl dlVar, euw euwVar) {
        File externalStorageDirectory;
        Context context = (Context) euwVar.e;
        String str = (String) euwVar.f;
        if (context == null) {
            k530.l("Context can't be null. Please set up context in CsiConfiguration.");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            k530.l("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
            return;
        }
        String str2 = (String) euwVar.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) euwVar.d;
        HashMap map = (HashMap) dlVar.e;
        dlVar.g = context;
        dlVar.h = str;
        dlVar.f = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        dlVar.j = atomicBoolean;
        atomicBoolean.set(((Boolean) yb40.c.e()).booleanValue());
        if (((AtomicBoolean) dlVar.j).get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            dlVar.k = new File(new File(externalStorageDirectory, "sdk_csi_data.txt").getPath());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((LinkedHashMap) dlVar.d).put((String) entry.getKey(), (String) entry.getValue());
        }
        qp40.a.execute(new o340(dlVar, (byte) 7));
        ya40 ya40Var = ya40.c;
        map.put("action", ya40Var);
        map.put("ad_format", ya40Var);
        map.put("e", ya40.d);
    }

    public static final Set o(za50 za50Var, pp40 pp40Var) {
        return ((Boolean) ec40.a.e()).booleanValue() ? Collections.singleton(new i450(za50Var, pp40Var)) : Collections.EMPTY_SET;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 18:
                ((e150) obj).l(qq50.e(11, null, null));
                break;
            case 19:
                ((y070) obj).C2();
                break;
            default:
                ((w250) obj).h();
                break;
        }
    }

    @Override // defpackage.vo00
    public Object apply(Object obj) {
        return ((hq60) obj).a();
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 21:
                cw60.c.get();
                Long l = (Long) fw60.P.a();
                l.getClass();
                return l;
            case 22:
                cw60.c.get();
                Long l2 = (Long) fw60.w.a();
                l2.getClass();
                return l2;
            case 23:
            default:
                cw60.c.get();
                return (String) fw60.E.a();
            case 24:
                hz60.c.get();
                return Integer.valueOf((int) ((Long) kz60.d.a()).longValue());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.v.a()).longValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return (String) fw60.f.a();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                k070.c.get();
                Boolean bool = (Boolean) m070.a.a();
                bool.getClass();
                return bool;
        }
    }

    @Override // defpackage.fs30
    public cs30[] e(Uri uri, Map map) {
        AtomicInteger atomicInteger = ts40.v;
        jw30 jw30Var = new jw30();
        nv30 nv30Var = new nv30();
        m160 m160Var = o160.c;
        return new cs30[]{jw30Var, nv30Var, new hw30(jx30.o1, 32, g260.f)};
    }

    @Override // defpackage.mb60
    public Object f(ze50 ze50Var) {
        k860 k860Var = (k860) ze50Var;
        return new ea60(((qg60) k860Var.b.b).b(), k860Var.c);
    }

    @Override // defpackage.ah20
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // defpackage.ah20
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // com.userleap.internal.sessions.util.ViewRedactor
    public boolean shouldRedact(View view) {
        view.getClass();
        return (view instanceof EditText) && ((EditText) view).getInputType() == 129;
    }

    @Override // defpackage.es30
    public xs30 v(int i, int i2) {
        return new bs30();
    }

    @Override // defpackage.es30
    public void u() {
    }

    @Override // defpackage.yzw
    public long i(long j) {
        return j;
    }

    @Override // defpackage.es30
    public void w(rs30 rs30Var) {
    }

    @Override // defpackage.wl40
    public void c(String str, Throwable th) {
    }

    @Override // defpackage.wl40
    public void d(Throwable th, String str, float f) {
    }
}
