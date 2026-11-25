package com.alltrails.alltrails.ui.photo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.google.android.material.textfield.TextInputEditText;
import defpackage.a8k;
import defpackage.al5;
import defpackage.de00;
import defpackage.edq;
import defpackage.hzg;
import defpackage.obq;
import defpackage.oy2;
import defpackage.pcz;
import defpackage.pd00;
import defpackage.qbz;
import defpackage.t8k;
import defpackage.tvu;
import defpackage.uk8;
import defpackage.v78;
import defpackage.vd00;
import defpackage.vf3;
import defpackage.wd00;
import defpackage.yd5;
import defpackage.yxd;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/photo/TrailPhotoEditFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "wd00", "egj", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailPhotoEditFragment extends BaseFragment {
    public pd00 f;
    public a8k g;
    public de00 h;
    public t8k i;
    public pcz j;
    public wd00 k;
    public yxd l;
    public final al5 m = new al5();

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0() {
        pd00 trailPhoto;
        String localPath;
        pd00 trailPhoto2;
        pd00 trailPhoto3;
        pd00 pd00Var = this.f;
        String title = null;
        if (pd00Var != null && !pd00Var.equals(pd00.NONE)) {
            String strC = obq.c(this.f, requireContext());
            pd00 pd00Var2 = this.f;
            if ((pd00Var2 != null ? pd00Var2.getLocalPath() : null) != null) {
                pd00 pd00Var3 = this.f;
                File file = new File(pd00Var3 != null ? pd00Var3.getLocalPath() : null);
                yxd yxdVar = this.l;
                if (yxdVar == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                oy2.P((ImageView) yxdVar.d, file, null, strC, null, 26);
            } else if (strC != null) {
                yxd yxdVar2 = this.l;
                if (yxdVar2 == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                oy2.R((ImageView) yxdVar2.d, new String[]{strC}, null, null, null, null, null, null, null, null, null, 4094);
            }
            yxd yxdVar3 = this.l;
            if (yxdVar3 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            TextInputEditText textInputEditText = (TextInputEditText) yxdVar3.e;
            pd00 pd00Var4 = this.f;
            textInputEditText.setText(pd00Var4 != null ? pd00Var4.getTitle() : null);
            return;
        }
        a8k a8kVar = this.g;
        if (a8kVar == null || a8kVar.equals(a8k.NONE)) {
            return;
        }
        Context contextRequireContext = requireContext();
        a8k a8kVar2 = this.g;
        String strC2 = obq.c(a8kVar2 != null ? a8kVar2.getTrailPhoto() : null, contextRequireContext);
        a8k a8kVar3 = this.g;
        if (((a8kVar3 == null || (trailPhoto3 = a8kVar3.getTrailPhoto()) == null) ? null : trailPhoto3.getLocalPath()) != null) {
            a8k a8kVar4 = this.g;
            if (a8kVar4 == null || (trailPhoto2 = a8kVar4.getTrailPhoto()) == null || (localPath = trailPhoto2.getLocalPath()) == null) {
                localPath = "";
            }
            File file2 = new File(localPath);
            yxd yxdVar4 = this.l;
            if (yxdVar4 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            oy2.P((ImageView) yxdVar4.d, file2, null, strC2, null, 26);
        } else if (strC2 != null) {
            yxd yxdVar5 = this.l;
            if (yxdVar5 == null) {
                Intrinsics.l("binding");
                throw null;
            }
            oy2.R((ImageView) yxdVar5.d, new String[]{strC2}, null, null, null, null, null, null, null, null, null, 4094);
        }
        yxd yxdVar6 = this.l;
        if (yxdVar6 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        TextInputEditText textInputEditText2 = (TextInputEditText) yxdVar6.e;
        a8k a8kVar5 = this.g;
        if (a8kVar5 != null && (trailPhoto = a8kVar5.getTrailPhoto()) != null) {
            title = trailPhoto.getTitle();
        }
        textInputEditText2.setText(title);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x0095  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        wd00 wd00Var;
        layoutInflater.getClass();
        this.l = yxd.d(layoutInflater, viewGroup);
        Bundle arguments = getArguments();
        Long lValueOf = arguments != null ? Long.valueOf(arguments.getLong("TRAIL_PHOTO_LOCAL_ID", 0L)) : null;
        Bundle arguments2 = getArguments();
        Long lValueOf2 = arguments2 != null ? Long.valueOf(arguments2.getLong("MAP_PHOTO_LOCAL_ID", 0L)) : null;
        if (lValueOf != null) {
            byte b = 1;
            if (hzg.J(lValueOf)) {
                de00 de00Var = this.h;
                if (de00Var == null) {
                    Intrinsics.l("trailPhotoRepository");
                    throw null;
                }
                byte b2 = 2;
                yd5 yd5VarH = new vf3(new uk8(de00Var, lValueOf.longValue(), b2), (byte) 2).r(pd00.NONE).l(tvu.a).g(tvu.e).h(new qbz(new vd00(this, (byte) 0), b2), new qbz(new vd00(this, b), (byte) 3));
                al5 al5Var = this.m;
                al5Var.getClass();
                al5Var.a(yd5VarH);
            } else if (lValueOf2 != null && lValueOf2.longValue() != 0) {
                wd00Var = this.k;
                if (wd00Var != null) {
                    Intrinsics.l("dataManager");
                    throw null;
                }
                this.g = ((v78) wd00Var).u(lValueOf2.longValue());
                a0();
            }
        } else if (lValueOf2 != null) {
            wd00Var = this.k;
            if (wd00Var != null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            this.g = ((v78) wd00Var).u(lValueOf2.longValue());
            a0();
        }
        yxd yxdVar = this.l;
        if (yxdVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        ((DenaliButtonPrimaryMedium) yxdVar.c).setOnClickListener(new edq(this, (byte) 21));
        yxd yxdVar2 = this.l;
        if (yxdVar2 != null) {
            return yxdVar2.c();
        }
        Intrinsics.l("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.m.d();
        super.onDestroyView();
    }
}
