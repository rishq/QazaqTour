package com.alltrails.invalid.localmunity.feed.review;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.alltrails.ui.recordingdetail.ReviewConfirmationDialogFragment;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.a930;
import defpackage.c55;
import defpackage.dfs;
import defpackage.dl20;
import defpackage.e6;
import defpackage.ecf;
import defpackage.ecs;
import defpackage.fyd;
import defpackage.gt;
import defpackage.ihs;
import defpackage.isg;
import defpackage.kx50;
import defpackage.l0;
import defpackage.l8i;
import defpackage.lcr;
import defpackage.ln1;
import defpackage.mcr;
import defpackage.myh;
import defpackage.owm;
import defpackage.ox50;
import defpackage.p8b;
import defpackage.qr0;
import defpackage.qs00;
import defpackage.qxa;
import defpackage.to6;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vnh;
import defpackage.vzs;
import defpackage.w1;
import defpackage.w45;
import defpackage.x3s;
import defpackage.z45;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/community/feed/review/AddOrEditReviewBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "ihs", "x3s", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AddOrEditReviewBottomSheet extends BottomSheetDialogFragment {
    public final v2y A;
    public final v2y B;
    public final v2y C;
    public final v2y D;
    public final v2y E;
    public fyd F;
    public owm r;
    public gt s;
    public ecf t;
    public to6 u;
    public z45 v;
    public final v2y w;
    public final v2y x;
    public ox50 y;
    public final v2y z;

    public AddOrEditReviewBottomSheet() {
        final byte b = 0;
        this.w = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b2) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.x = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b3) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        final byte b3 = 2;
        this.z = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b4) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        this.A = myh.b(new e6(this, b3));
        final byte b4 = 3;
        this.B = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b5) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        final byte b5 = 4;
        this.C = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b6) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        final byte b6 = 5;
        this.D = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b7) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
        final byte b7 = 6;
        this.E = myh.b(new Function0(this) { // from class: et
            public final /* synthetic */ AddOrEditReviewBottomSheet c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = this.c;
                switch (b8) {
                    case 0:
                        owm owmVar = addOrEditReviewBottomSheet.r;
                        if (owmVar == null) {
                            Intrinsics.l("reviewViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar = new ft((eor) owmVar.c, (byte) 1);
                        ll20 viewModelStore = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore.getClass();
                        defaultViewModelCreationExtras.getClass();
                        return (ihs) new euw(viewModelStore, ftVar, defaultViewModelCreationExtras).l(tos.a.b(bl20.class), "AddReviewBottomSheet.review_view_model_key");
                    case 1:
                        gt gtVar = addOrEditReviewBottomSheet.s;
                        if (gtVar == null) {
                            Intrinsics.l("detailViewModelFactoryProvider");
                            throw null;
                        }
                        ft ftVar2 = new ft(gtVar.a, (byte) 0);
                        ll20 viewModelStore2 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras2 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore2.getClass();
                        defaultViewModelCreationExtras2.getClass();
                        return (dfs) new euw(viewModelStore2, ftVar2, defaultViewModelCreationExtras2).l(tos.a.b(bl20.class), "AddReviewBottomSheet.detail_view_model_key");
                    case 2:
                        ox50 ox50Var = addOrEditReviewBottomSheet.y;
                        if (ox50Var == null) {
                            Intrinsics.l("recentReviewsViewModelFactoryProvider");
                            throw null;
                        }
                        Long l = (Long) addOrEditReviewBottomSheet.D.getValue();
                        r18 r18Var = (r18) ox50Var.c;
                        r18Var.getClass();
                        s3s s3sVar = new s3s(r18Var, l);
                        ll20 viewModelStore3 = addOrEditReviewBottomSheet.getViewModelStore();
                        hw6 defaultViewModelCreationExtras3 = addOrEditReviewBottomSheet.getDefaultViewModelCreationExtras();
                        viewModelStore3.getClass();
                        defaultViewModelCreationExtras3.getClass();
                        return (x3s) new euw(viewModelStore3, s3sVar, defaultViewModelCreationExtras3).l(tos.a.b(bl20.class), "AddReviewBottomSheet.recent_reviews_view_model_key");
                    case 3:
                        Bundle arguments = addOrEditReviewBottomSheet.getArguments();
                        if (arguments != null) {
                            return Long.valueOf(arguments.getLong("AddReviewBottomSheet.activity_remote_id_key"));
                        }
                        k530.f("Activity remote ID must be present");
                        return null;
                    case 4:
                        Bundle arguments2 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments2 != null) {
                            return Boolean.valueOf(arguments2.getBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key"));
                        }
                        k530.f("isActivityOwnedBySelfUser must be present");
                        return null;
                    case 5:
                        Bundle arguments3 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments3 == null || !arguments3.containsKey("AddReviewBottomSheet.trail_remote_id_key")) {
                            return null;
                        }
                        return Long.valueOf(arguments3.getLong("AddReviewBottomSheet.trail_remote_id_key"));
                    default:
                        Bundle arguments4 = addOrEditReviewBottomSheet.getArguments();
                        if (arguments4 != null) {
                            qr0 qr0Var = qr0.values()[arguments4.getInt("AddReviewBottomSheet.review_source_key", qr0.values()[0].ordinal())];
                            if (qr0Var != null) {
                                return qr0Var;
                            }
                        }
                        k530.f("reviewSource is required");
                        return null;
                }
            }
        });
    }

    public final ihs c0() {
        return (ihs) this.w.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = fyd.y;
        fyd fydVar = (fyd) z68.c(layoutInflater, R.layout.fragment_recording_review_edit_bottomsheet, viewGroup, false);
        fydVar.getClass();
        this.F = fydVar;
        View view = fydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        v2y v2yVar = this.x;
        float f = ((ecs) ((dfs) v2yVar.getValue()).y.b.getValue()).u;
        String str = ((ecs) ((dfs) v2yVar.getValue()).y.b.getValue()).v;
        Float f2 = (Float) c0().f.d();
        String str2 = (String) c0().g.d();
        c0().C6((qr0) this.E.getValue());
        if (!Intrinsics.b(f, f2) || !str.equals(str2)) {
            z45 z45Var = this.v;
            Continuation continuation = null;
            if (z45Var == null) {
                Intrinsics.l("updateMapReview");
                throw null;
            }
            String str3 = ((vzs) this.A.getValue()).a;
            long jLongValue = ((Number) this.B.getValue()).longValue();
            int iFloatValue = f2 != null ? (int) f2.floatValue() : 0;
            switch (z45Var.a) {
                case 0:
                    ((c55) ((CommunityActivity) z45Var.b).M.getValue()).c.b(new w45(jLongValue, str3, str2, iFloatValue));
                    break;
                default:
                    dl20 dl20Var = ((mcr) ((ProfileActivity) z45Var.b).M.getValue()).c;
                    dl20Var.getClass();
                    lcr lcrVar = new lcr(jLongValue, str3, str2, iFloatValue);
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(lcrVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) lcrVar, continuation, (byte) 29), 3);
                    break;
            }
            new ReviewConfirmationDialogFragment().b0(getParentFragmentManager(), "ReviewConfirmationDialogFragment");
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        String string = getText(R.string.save_flow_review_hint).toString();
        fyd fydVar = this.F;
        Continuation continuation = null;
        if (fydVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar.s.setHint(Html.fromHtml(string, 63));
        fyd fydVar2 = this.F;
        if (fydVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar2.s(this);
        fyd fydVar3 = this.F;
        if (fydVar3 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar3.w(c0());
        fyd fydVar4 = this.F;
        if (fydVar4 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar4.v((x3s) this.z.getValue());
        fyd fydVar5 = this.F;
        if (fydVar5 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar5.u.getPaint().setUnderlineText(true);
        fyd fydVar6 = this.F;
        if (fydVar6 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        fydVar6.u(new kx50((Object) this, (byte) 2));
        vnh vnhVarD0 = ln1.D0(c0().i, "AddReviewBottomSheet", null, null, new w1(this, (byte) 10), 6);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new l0(this, continuation, (byte) 4), 3);
    }
}
