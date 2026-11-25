package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;
import android.os.Trace;
import android.view.Surface;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Value;
import com.mapbox.common.SettingsService;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sju implements fpk, hh30, zw30, uh60, up40, wk6, b260, a350 {
    public static final /* synthetic */ sju c = new sju((byte) 15);
    public final /* synthetic */ byte b;

    public sju(vwh vwhVar) {
        this.b = (byte) 10;
    }

    public static final nqu d(qnl qnlVar) {
        int i = SavedActivity.y1;
        switch (rju.a[qnlVar.ordinal()]) {
            case 1:
                return nqu.Lists;
            case 2:
                return nqu.DownloadedMaps;
            case 3:
                return nqu.Activities;
            case 4:
                return nqu.Completed;
            case 5:
                return nqu.Parks;
            case 6:
                return nqu.Areas;
            case 7:
                return nqu.SavedTabDownloads;
            case 8:
                return nqu.Invites;
            default:
                k530.a();
                return null;
        }
    }

    public static MediaCodec g(sb60 sb60Var) throws IOException {
        String str = ((kpk) sb60Var.c).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static Intent h(Context context, u8h u8hVar, itl itlVar) {
        context.getClass();
        u8hVar.getClass();
        Intent intent = new Intent(context, (Class<?>) SavedActivity.class);
        nn1.C(intent, u8hVar, itlVar);
        intent.putExtra("saved_allow_back_to_previous_activity", false);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    public static Map i(ArrayList arrayList) {
        Integer intOrNull;
        Object contents;
        SettingsService settingsServiceFactory = SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT);
        List<String> listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList));
        ArrayList arrayList2 = new ArrayList();
        for (String str : listM0) {
            Value value = settingsServiceFactory.get("com.mapbox.maps.experimental.tileset.maxzoom." + str).getValue();
            if (value == null || (contents = value.getContents()) == null) {
                intOrNull = null;
            } else if (contents instanceof Number) {
                intOrNull = Integer.valueOf(((Number) contents).intValue());
            } else if (contents instanceof String) {
                intOrNull = StringsKt.toIntOrNull((String) contents);
            } else {
                intOrNull = null;
            }
            Pair pair = intOrNull != null ? new Pair(str, Integer.valueOf(intOrNull.intValue())) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return sjk.l(arrayList2);
    }

    public static boolean k() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 14:
                zvz.N("Ending javascript session.");
                yh40 yh40Var = (yh40) ((xh40) obj);
                HashSet<AbstractMap.SimpleEntry> hashSet = yh40Var.c;
                for (AbstractMap.SimpleEntry simpleEntry : hashSet) {
                    zvz.N("Unregistering eventhandler: ".concat(String.valueOf(((jf40) simpleEntry.getValue()).toString())));
                    yh40Var.b.i((String) simpleEntry.getKey(), (jf40) simpleEntry.getValue());
                }
                hashSet.clear();
                break;
            case 20:
                ((y050) obj).c();
                break;
            case 22:
                ((b450) obj).c();
                break;
            default:
                zf50 zf50VarI = ((z850) obj).a.i();
                kg50 kg50VarE = null;
                if (zf50VarI != null) {
                    try {
                        kg50VarE = zf50VarI.e();
                        break;
                    } catch (RemoteException unused) {
                    }
                }
                if (kg50VarE != null) {
                    try {
                        kg50VarE.c();
                    } catch (RemoteException e) {
                        zvz.X("Unable to call onVideoEnd()", e);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 17:
                dx60.c.get();
                Boolean bool = (Boolean) gx60.a.a();
                bool.getClass();
                return bool;
            case 18:
                pw60.c.get();
                Boolean bool2 = (Boolean) uw60.a.a();
                bool2.getClass();
                return bool2;
            case 19:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.W.a()).longValue());
            case 20:
            case 22:
            case 23:
            default:
                pz60.c.get();
                Boolean bool3 = (Boolean) rz60.b.a();
                bool3.getClass();
                return bool3;
            case 21:
                cw60.c.get();
                Long l = (Long) fw60.N.a();
                l.getClass();
                return l;
            case 24:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.a0.a()).longValue());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hz60.c.get();
                Long l2 = (Long) kz60.b.a();
                l2.getClass();
                return l2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.d.a()).longValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.j.a();
        }
    }

    @Override // defpackage.zw30
    public rs30 c() {
        return new gs30(-9223372036854775807L, 0L);
    }

    @Override // defpackage.zw30
    public long e(ds30 ds30Var) {
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // defpackage.fpk
    public gpk f(sb60 sb60Var) throws Throwable {
        MediaCodec mediaCodecG = null;
        try {
            mediaCodecG = g(sb60Var);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) sb60Var.f;
            mediaCodecG.configure((MediaFormat) sb60Var.d, surface, (MediaCrypto) sb60Var.g, (surface == null && ((kpk) sb60Var.c).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecG.start();
            Trace.endSection();
            return new w2y(mediaCodecG, (nmj) sb60Var.h);
        } catch (IOException e) {
            e = e;
            if (mediaCodecG != null) {
                mediaCodecG.release();
            }
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            if (mediaCodecG != null) {
                mediaCodecG.release();
            }
            throw e;
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        switch (this.b) {
            case 15:
                return null;
            default:
                return Boolean.valueOf(task.isSuccessful());
        }
    }

    public /* synthetic */ sju(byte b) {
        this.b = b;
    }

    @Override // defpackage.zw30
    public void j(long j) {
    }

    @Override // defpackage.hh30
    public Object a() {
        return new igu((byte) 10);
    }
}
