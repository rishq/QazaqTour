package defpackage;

import android.content.res.AssetFileDescriptor;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.qazaqtour.denali.view.DenaliTabLayout;
import com.userleap.internal.data.ReplayRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class onu implements wvm, e710, ah20, nj30, zr30, uh60, zh40, b260, a350, or50, bz40 {
    public final /* synthetic */ byte b;

    public onu(w5u w5uVar) {
        this.b = (byte) 2;
    }

    public static RectF i(DenaliTabLayout denaliTabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (denaliTabLayout.B || !(view instanceof w4y)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        w4y w4yVar = (w4y) view;
        int contentWidth = w4yVar.getContentWidth();
        int contentHeight = w4yVar.getContentHeight();
        int iD = (int) ga20.d(24, w4yVar.getContext());
        if (contentWidth < iD) {
            contentWidth = iD;
        }
        int right = (w4yVar.getRight() + w4yVar.getLeft()) / 2;
        int bottom = (w4yVar.getBottom() + w4yVar.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    public static nnu j(nnu nnuVar) {
        nnuVar.getClass();
        return nnu.c(nnuVar, null, null, null, fap.a, 15);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 21:
                ((q250) obj).j();
                break;
            default:
                ((e450) obj).i();
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 15:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.g.a();
                bool.getClass();
                return bool;
            case 16:
            case 17:
            case 21:
            case 22:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            default:
                rw60.c.get();
                Boolean bool2 = (Boolean) xw60.b.a();
                bool2.getClass();
                return bool2;
            case 18:
                jy60.c.get();
                Boolean bool3 = (Boolean) ny60.a.a();
                bool3.getClass();
                return bool3;
            case 19:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.Y.a()).longValue());
            case 20:
                cw60.c.get();
                return (String) fw60.c0.a();
            case 23:
                cw60.c.get();
                Long l = (Long) fw60.x.a();
                l.getClass();
                return l;
            case 24:
                cw60.c.get();
                Long l2 = (Long) fw60.X.a();
                l2.getClass();
                return l2;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                pz60.c.get();
                Boolean bool4 = (Boolean) rz60.c.a();
                bool4.getClass();
                return bool4;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ay60.c.get();
                Boolean bool5 = (Boolean) cy60.a.a();
                bool5.getClass();
                return bool5;
        }
    }

    @Override // defpackage.nj30
    public hpk d(ReplayRequest replayRequest) {
        return new hpk(replayRequest, (byte) 24);
    }

    @Override // defpackage.zh40
    public Object e(JSONObject jSONObject) {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(ei40.a));
    }

    public void f(lp20 lp20Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        lp20Var.getClass();
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1838861213);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lp20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.F0(-1914062485);
            j0x.c(function0, lp20Var.a, phw.c(o7lVar, 1.0f), 3, Integer.valueOf(lp20Var.b), wceVar, ((i2 >> 3) & 14) | 3072, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) this, (Object) lp20Var, (Object) function0, (Object) o7lVar, i, (byte) 15);
        }
    }

    @Override // defpackage.ah20
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // defpackage.ah20
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public void k(DenaliTabLayout denaliTabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFI = i(denaliTabLayout, view);
        RectF rectFI2 = i(denaliTabLayout, view2);
        drawable.setBounds(ve1.c((int) rectFI.left, f, (int) rectFI2.left), drawable.getBounds().top, ve1.c((int) rectFI.right, f, (int) rectFI2.right), drawable.getBounds().bottom);
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        b40 b40Var = (b40) obj;
        ue3Var.getClass();
        b40Var.getClass();
        wq10 user = b40Var.getUser();
        return ue3Var.b(user != null ? user.getRemoteId() : 0L) ? b710.a : c710.a;
    }

    public /* synthetic */ onu(byte b) {
        this.b = b;
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        zvz.N("Ad request signals:");
        zvz.N(jSONObject.toString(2));
        return jSONObject;
    }

    @Override // defpackage.wvm
    public void c(NestedScrollView nestedScrollView, int i) {
    }

    @Override // defpackage.zr30, defpackage.b260
    public Constructor b() {
        int[] iArr = as30.d;
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(cs30.class).getConstructor(null);
    }

    @Override // defpackage.b260
    public zf50 b() {
        return null;
    }
}
