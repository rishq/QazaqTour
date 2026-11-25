package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import defpackage.apy;
import defpackage.bpy;
import defpackage.cpy;
import defpackage.dpy;
import defpackage.f6s;
import defpackage.hua;
import defpackage.iqf;
import defpackage.k6k;
import defpackage.ntk;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.uoy;
import defpackage.wce;
import defpackage.yze;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    /* JADX WARN: Code duplicated, block: B:41:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    public static final void a(MapOptionsConfirmationDialogFragment.Parameters parameters, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        wce wceVar;
        cpy bpyVar;
        uoy uoyVarE;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-247332084);
        int i2 = i | (wceVar2.h(parameters) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024);
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            bpy bpyVar2 = new bpy(R.string.delete_map_download_message_title_type_experiment);
            if (parameters == null) {
                bpyVar = null;
            } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.CancelMapDownload) {
                bpyVar = new bpy(R.string.cancel_map_download_message);
            } else if (parameters instanceof MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload) {
                MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload deleteMapDownload = (MapOptionsConfirmationDialogFragment.Parameters.DeleteMapDownload) parameters;
                boolean z = deleteMapDownload.e;
                if (z) {
                    ntk ntkVar = deleteMapDownload.c;
                    double d = ntkVar.a;
                    if (d > 0.0d) {
                        if (d > 1000.0d) {
                            yze yzeVarB = ntkVar.b();
                            Locale locale = Locale.getDefault();
                            locale.getClass();
                            uoyVarE = dpy.e(R.string.size_in_gb, new apy(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(yzeVarB.a)}, 1))));
                        } else {
                            Locale locale2 = Locale.getDefault();
                            locale2.getClass();
                            uoyVarE = dpy.e(R.string.size_in_mb, new apy(String.format(locale2, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1))));
                        }
                        bpyVar = dpy.e(R.string.delete_map_download_message_type_experiment, uoyVarE);
                    } else if (z) {
                        bpyVar = new bpy(R.string.delete_map_download_message_indeterimnate_type_experiment);
                    } else {
                        bpyVar = new bpy(R.string.delete_map_download_message_unsupported_type);
                    }
                } else if (z) {
                    bpyVar = new bpy(R.string.delete_map_download_message_unsupported_type);
                } else {
                    bpyVar = new bpy(R.string.delete_map_download_message_indeterimnate_type_experiment);
                }
            } else {
                bpyVar = null;
            }
            bpy bpyVar3 = new bpy(R.string.delete_map_download_message_positive);
            bpy bpyVar4 = new bpy(R.string.delete_map_download_message_negative);
            ss4 ss4Var = ss4.i;
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hua(function0, (byte) 29);
                wceVar2.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            boolean z3 = (i2 & 896) == 256;
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new k6k(function1, (byte) 0);
                wceVar2.R0(objO1);
            }
            tb60 tb60Var2 = new tb60(bpyVar4, (Function0) objO1);
            boolean z4 = (i2 & 7168) == 2048;
            Object objO2 = wceVar2.o0();
            if (z4 || objO2 == pk5Var) {
                objO2 = new k6k(function2, (byte) 1);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            ss4Var.a(bpyVar2, tb60Var, tb60Var2, null, null, bpyVar, null, (Function0) objO2, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) parameters, (Object) function0, (Object) function1, (Object) function2, i, (byte) 16);
        }
    }
}
