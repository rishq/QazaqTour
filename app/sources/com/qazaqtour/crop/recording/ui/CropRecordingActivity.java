package com.qazaqtour.crop.recording.ui;

import android.os.Bundle;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import defpackage.a930;
import defpackage.aqu;
import defpackage.bb20;
import defpackage.cv9;
import defpackage.dy9;
import defpackage.el20;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gw;
import defpackage.ln1;
import defpackage.lx6;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.mx6;
import defpackage.myh;
import defpackage.sy6;
import defpackage.szr;
import defpackage.tcs;
import defpackage.tos;
import defpackage.uad;
import defpackage.ut3;
import defpackage.uy6;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vu9;
import defpackage.wu9;
import defpackage.x5;
import defpackage.z64;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class CropRecordingActivity extends mk1 {
    public static final long h;
    public static final /* synthetic */ int i = 0;
    public el20 c;
    public aqu d;
    public final v2y e;
    public final g7 f;
    public final v2y g = myh.b(new x5(this, this, 12));

    static {
        vu9 vu9Var = wu9.c;
        h = bb20.G0(500, cv9.MILLISECONDS);
    }

    public CropRecordingActivity() {
        final byte b = 0;
        this.e = myh.b(new Function0(this) { // from class: kx6
            public final /* synthetic */ CropRecordingActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                CropRecordingActivity cropRecordingActivity = this.c;
                switch (b2) {
                    case 0:
                        int i2 = CropRecordingActivity.i;
                        Serializable serializableExtra = cropRecordingActivity.getIntent().getSerializableExtra("recording_id");
                        serializableExtra.getClass();
                        return (tcs) serializableExtra;
                    default:
                        el20 el20Var = cropRecordingActivity.c;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b2 = 1;
        this.f = new g7(tos.a.b(uy6.class), new mx6(this, (byte) 0), new Function0(this) { // from class: kx6
            public final /* synthetic */ CropRecordingActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                CropRecordingActivity cropRecordingActivity = this.c;
                switch (b3) {
                    case 0:
                        int i2 = CropRecordingActivity.i;
                        Serializable serializableExtra = cropRecordingActivity.getIntent().getSerializableExtra("recording_id");
                        serializableExtra.getClass();
                        return (tcs) serializableExtra;
                    default:
                        el20 el20Var = cropRecordingActivity.c;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        }, new mx6(this, (byte) 1));
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        super.onCreate(bundle);
        uy6 uy6Var = (uy6) this.f.getValue();
        tcs tcsVar = (tcs) this.e.getValue();
        tcsVar.getClass();
        ln1.f0(a930.G(uy6Var), null, null, new sy6(uy6Var, tcsVar, null), 3);
        dy9.b(this, null, 3);
        mg5.a(this, new gh5(true, -1239110002, new lx6(this, (byte) 0)));
        ln1.f0(vbh.B(getLifecycle()), null, null, new gw(this, null, (byte) 16), 3);
        szr.f(getOnBackPressedDispatcher(), this, new z64(this, (byte) 19), 2);
    }

    public final uad s() {
        return (uad) this.g.getValue();
    }
}
