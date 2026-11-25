package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ws6 {
    public final mgl a;
    public final du6 b;
    public final Context c;
    public final ListLeaveArguments d;
    public final zqi e;
    public final zqi f;
    public final zqi g;
    public final mgl h;
    public final mgl i;
    public final mtk j;
    public final mtk k;
    public final mtk l;
    public final mtk m;

    public ws6(mgl mglVar, l8i l8iVar, du6 du6Var, Context context, ListLeaveArguments listLeaveArguments) {
        l8iVar.getClass();
        du6Var.getClass();
        context.getClass();
        listLeaveArguments.getClass();
        this.a = mglVar;
        this.b = du6Var;
        this.c = context;
        this.d = listLeaveArguments;
        final byte b = 0;
        this.e = new zqi(new Function0(this) { // from class: ts6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a aVar;
                byte b2 = b;
                ws6 ws6Var = this.c;
                switch (b2) {
                    case 0:
                        du6 du6Var2 = ws6Var.b;
                        tt6 tt6Var = du6Var2.C6().c;
                        long j = du6Var2.C6().d.c;
                        long j2 = du6Var2.C6().d.b;
                        hpr hprVar = du6Var2.n;
                        xt6 xt6Var = du6Var2.g;
                        PrivacyPreferenceType privacyPreferenceTypeA = eu6.a(tt6Var, j);
                        Long lValueOf = Long.valueOf(j2);
                        gu6 gu6Var = (gu6) du6Var2.l.d();
                        if (gu6Var == null || (aVar = gu6Var.g) == null) {
                            aVar = a.d.INSTANCE;
                        }
                        boolean z = du6Var2.C6().i;
                        xt6Var.getClass();
                        privacyPreferenceTypeA.getClass();
                        aVar.getClass();
                        hprVar.g(new g6o(privacyPreferenceTypeA, lValueOf, aVar, z));
                        return Unit.a;
                    case 1:
                        ws6Var.b.E6();
                        return Unit.a;
                    default:
                        du6 du6Var3 = ws6Var.b;
                        ListLeaveArguments listLeaveArguments2 = ws6Var.d;
                        du6Var3.getClass();
                        listLeaveArguments2.getClass();
                        long j3 = du6Var3.C6().d.b;
                        if (listLeaveArguments2 instanceof ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.TransferOwnershipInstantly(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsCollaborator.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.LeaveAsCollaborator(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.DeleteList.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.Delete(j3));
                        } else {
                            if (!listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b)) {
                                k530.a();
                                return null;
                            }
                            du6Var3.n.g(c5o.a);
                        }
                        return Unit.a;
                }
            }
        });
        final byte b2 = 1;
        this.f = new zqi(new Function0(this) { // from class: ts6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a aVar;
                byte b3 = b2;
                ws6 ws6Var = this.c;
                switch (b3) {
                    case 0:
                        du6 du6Var2 = ws6Var.b;
                        tt6 tt6Var = du6Var2.C6().c;
                        long j = du6Var2.C6().d.c;
                        long j2 = du6Var2.C6().d.b;
                        hpr hprVar = du6Var2.n;
                        xt6 xt6Var = du6Var2.g;
                        PrivacyPreferenceType privacyPreferenceTypeA = eu6.a(tt6Var, j);
                        Long lValueOf = Long.valueOf(j2);
                        gu6 gu6Var = (gu6) du6Var2.l.d();
                        if (gu6Var == null || (aVar = gu6Var.g) == null) {
                            aVar = a.d.INSTANCE;
                        }
                        boolean z = du6Var2.C6().i;
                        xt6Var.getClass();
                        privacyPreferenceTypeA.getClass();
                        aVar.getClass();
                        hprVar.g(new g6o(privacyPreferenceTypeA, lValueOf, aVar, z));
                        return Unit.a;
                    case 1:
                        ws6Var.b.E6();
                        return Unit.a;
                    default:
                        du6 du6Var3 = ws6Var.b;
                        ListLeaveArguments listLeaveArguments2 = ws6Var.d;
                        du6Var3.getClass();
                        listLeaveArguments2.getClass();
                        long j3 = du6Var3.C6().d.b;
                        if (listLeaveArguments2 instanceof ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.TransferOwnershipInstantly(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsCollaborator.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.LeaveAsCollaborator(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.DeleteList.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.Delete(j3));
                        } else {
                            if (!listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b)) {
                                k530.a();
                                return null;
                            }
                            du6Var3.n.g(c5o.a);
                        }
                        return Unit.a;
                }
            }
        });
        final byte b3 = 2;
        this.g = new zqi(new Function0(this) { // from class: ts6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a aVar;
                byte b4 = b3;
                ws6 ws6Var = this.c;
                switch (b4) {
                    case 0:
                        du6 du6Var2 = ws6Var.b;
                        tt6 tt6Var = du6Var2.C6().c;
                        long j = du6Var2.C6().d.c;
                        long j2 = du6Var2.C6().d.b;
                        hpr hprVar = du6Var2.n;
                        xt6 xt6Var = du6Var2.g;
                        PrivacyPreferenceType privacyPreferenceTypeA = eu6.a(tt6Var, j);
                        Long lValueOf = Long.valueOf(j2);
                        gu6 gu6Var = (gu6) du6Var2.l.d();
                        if (gu6Var == null || (aVar = gu6Var.g) == null) {
                            aVar = a.d.INSTANCE;
                        }
                        boolean z = du6Var2.C6().i;
                        xt6Var.getClass();
                        privacyPreferenceTypeA.getClass();
                        aVar.getClass();
                        hprVar.g(new g6o(privacyPreferenceTypeA, lValueOf, aVar, z));
                        return Unit.a;
                    case 1:
                        ws6Var.b.E6();
                        return Unit.a;
                    default:
                        du6 du6Var3 = ws6Var.b;
                        ListLeaveArguments listLeaveArguments2 = ws6Var.d;
                        du6Var3.getClass();
                        listLeaveArguments2.getClass();
                        long j3 = du6Var3.C6().d.b;
                        if (listLeaveArguments2 instanceof ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.TransferOwnershipInstantly(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsCollaborator.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.LeaveAsCollaborator(j3));
                        } else if (listLeaveArguments2.equals(ListLeaveArguments.DeleteList.b)) {
                            du6Var3.B6(new CollabListActionModalDialogConfig.Delete(j3));
                        } else {
                            if (!listLeaveArguments2.equals(ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b)) {
                                k530.a();
                                return null;
                            }
                            du6Var3.n.g(c5o.a);
                        }
                        return Unit.a;
                }
            }
        });
        mgl mglVar2 = new mgl("");
        sm30.z(mglVar2, l8iVar, l3j.J(mglVar, new Function1(this) { // from class: us6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                byte b4 = b2;
                ws6 ws6Var = this.c;
                switch (b4) {
                    case 0:
                        ((gu6) obj).getClass();
                        return Integer.valueOf(Intrinsics.f(ws6Var.d, ListLeaveArguments.DeleteList.b) ? R.string.collab_list_delete_list : R.string.collab_list_leave_list);
                    case 1:
                        gu6 gu6Var = (gu6) obj;
                        gu6Var.getClass();
                        tt6 tt6Var = gu6Var.c;
                        if (tt6Var != null) {
                            if (tt6Var instanceof rt6) {
                                return gu6Var.a;
                            }
                            if (tt6Var instanceof st6) {
                                String string = ws6Var.c.getString(R.string.my_favorites);
                                string.getClass();
                                return string;
                            }
                        }
                        k530.a();
                        return null;
                    case 2:
                        String str = (String) obj;
                        gu6 gu6Var2 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str, gu6Var2 != null ? gu6Var2.a : null)) {
                            du6 du6Var2 = ws6Var.b;
                            str.getClass();
                            du6Var2.getClass();
                            mgl mglVar3 = du6Var2.l;
                            gu6 gu6VarC6 = du6Var2.C6();
                            gu6VarC6.getClass();
                            mglVar3.k(gu6.a(gu6VarC6, str, null, null, null, 0, null, false, null, 1022));
                        }
                        return Unit.a;
                    case 3:
                        String str2 = (String) obj;
                        gu6 gu6Var3 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str2, gu6Var3 != null ? gu6Var3.b : null)) {
                            du6 du6Var3 = ws6Var.b;
                            str2.getClass();
                            du6Var3.getClass();
                            mgl mglVar4 = du6Var3.l;
                            gu6 gu6VarC7 = du6Var3.C6();
                            gu6VarC7.getClass();
                            mglVar4.k(gu6.a(gu6VarC7, null, str2, null, null, 0, null, false, null, 1021));
                        }
                        return Unit.a;
                    default:
                        gu6 gu6Var4 = (gu6) obj;
                        gu6Var4.getClass();
                        Context context2 = ws6Var.c;
                        a aVar = gu6Var4.g;
                        aVar.getClass();
                        a.b bVar = a.Companion;
                        if (aVar.equals(bVar.getPUBLIC())) {
                            i = R.string.privacy_preference_level_public;
                        } else if (aVar.equals(bVar.getFOLLOWERS_ONLY())) {
                            i = R.string.privacy_preference_level_followers_only;
                        } else if (aVar.equals(bVar.getONLY_ME())) {
                            i = R.string.privacy_preference_level_private;
                        } else if (aVar.equals(bVar.getOFF())) {
                            i = R.string.privacy_preference_level_no;
                        } else if (aVar.equals(bVar.getON())) {
                            i = R.string.privacy_preference_level_yes;
                        } else {
                            i = aVar.equals(a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                        }
                        return context2.getString(i);
                }
            }
        }));
        this.h = mglVar2;
        mgl mglVar3 = new mgl("");
        sm30.z(mglVar3, l8iVar, l3j.J(mglVar, new r36((byte) 27)));
        this.i = mglVar3;
        this.j = l3j.E(l3j.J(mglVar, new r36((byte) 28)));
        mglVar2.e(l8iVar, new vs6(new Function1(this) { // from class: us6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                byte b4 = b3;
                ws6 ws6Var = this.c;
                switch (b4) {
                    case 0:
                        ((gu6) obj).getClass();
                        return Integer.valueOf(Intrinsics.f(ws6Var.d, ListLeaveArguments.DeleteList.b) ? R.string.collab_list_delete_list : R.string.collab_list_leave_list);
                    case 1:
                        gu6 gu6Var = (gu6) obj;
                        gu6Var.getClass();
                        tt6 tt6Var = gu6Var.c;
                        if (tt6Var != null) {
                            if (tt6Var instanceof rt6) {
                                return gu6Var.a;
                            }
                            if (tt6Var instanceof st6) {
                                String string = ws6Var.c.getString(R.string.my_favorites);
                                string.getClass();
                                return string;
                            }
                        }
                        k530.a();
                        return null;
                    case 2:
                        String str = (String) obj;
                        gu6 gu6Var2 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str, gu6Var2 != null ? gu6Var2.a : null)) {
                            du6 du6Var2 = ws6Var.b;
                            str.getClass();
                            du6Var2.getClass();
                            mgl mglVar4 = du6Var2.l;
                            gu6 gu6VarC6 = du6Var2.C6();
                            gu6VarC6.getClass();
                            mglVar4.k(gu6.a(gu6VarC6, str, null, null, null, 0, null, false, null, 1022));
                        }
                        return Unit.a;
                    case 3:
                        String str2 = (String) obj;
                        gu6 gu6Var3 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str2, gu6Var3 != null ? gu6Var3.b : null)) {
                            du6 du6Var3 = ws6Var.b;
                            str2.getClass();
                            du6Var3.getClass();
                            mgl mglVar5 = du6Var3.l;
                            gu6 gu6VarC7 = du6Var3.C6();
                            gu6VarC7.getClass();
                            mglVar5.k(gu6.a(gu6VarC7, null, str2, null, null, 0, null, false, null, 1021));
                        }
                        return Unit.a;
                    default:
                        gu6 gu6Var4 = (gu6) obj;
                        gu6Var4.getClass();
                        Context context2 = ws6Var.c;
                        a aVar = gu6Var4.g;
                        aVar.getClass();
                        a.b bVar = a.Companion;
                        if (aVar.equals(bVar.getPUBLIC())) {
                            i = R.string.privacy_preference_level_public;
                        } else if (aVar.equals(bVar.getFOLLOWERS_ONLY())) {
                            i = R.string.privacy_preference_level_followers_only;
                        } else if (aVar.equals(bVar.getONLY_ME())) {
                            i = R.string.privacy_preference_level_private;
                        } else if (aVar.equals(bVar.getOFF())) {
                            i = R.string.privacy_preference_level_no;
                        } else if (aVar.equals(bVar.getON())) {
                            i = R.string.privacy_preference_level_yes;
                        } else {
                            i = aVar.equals(a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                        }
                        return context2.getString(i);
                }
            }
        }, (byte) 0));
        final byte b4 = 3;
        mglVar3.e(l8iVar, new vs6(new Function1(this) { // from class: us6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                byte b5 = b4;
                ws6 ws6Var = this.c;
                switch (b5) {
                    case 0:
                        ((gu6) obj).getClass();
                        return Integer.valueOf(Intrinsics.f(ws6Var.d, ListLeaveArguments.DeleteList.b) ? R.string.collab_list_delete_list : R.string.collab_list_leave_list);
                    case 1:
                        gu6 gu6Var = (gu6) obj;
                        gu6Var.getClass();
                        tt6 tt6Var = gu6Var.c;
                        if (tt6Var != null) {
                            if (tt6Var instanceof rt6) {
                                return gu6Var.a;
                            }
                            if (tt6Var instanceof st6) {
                                String string = ws6Var.c.getString(R.string.my_favorites);
                                string.getClass();
                                return string;
                            }
                        }
                        k530.a();
                        return null;
                    case 2:
                        String str = (String) obj;
                        gu6 gu6Var2 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str, gu6Var2 != null ? gu6Var2.a : null)) {
                            du6 du6Var2 = ws6Var.b;
                            str.getClass();
                            du6Var2.getClass();
                            mgl mglVar4 = du6Var2.l;
                            gu6 gu6VarC6 = du6Var2.C6();
                            gu6VarC6.getClass();
                            mglVar4.k(gu6.a(gu6VarC6, str, null, null, null, 0, null, false, null, 1022));
                        }
                        return Unit.a;
                    case 3:
                        String str2 = (String) obj;
                        gu6 gu6Var3 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str2, gu6Var3 != null ? gu6Var3.b : null)) {
                            du6 du6Var3 = ws6Var.b;
                            str2.getClass();
                            du6Var3.getClass();
                            mgl mglVar5 = du6Var3.l;
                            gu6 gu6VarC7 = du6Var3.C6();
                            gu6VarC7.getClass();
                            mglVar5.k(gu6.a(gu6VarC7, null, str2, null, null, 0, null, false, null, 1021));
                        }
                        return Unit.a;
                    default:
                        gu6 gu6Var4 = (gu6) obj;
                        gu6Var4.getClass();
                        Context context2 = ws6Var.c;
                        a aVar = gu6Var4.g;
                        aVar.getClass();
                        a.b bVar = a.Companion;
                        if (aVar.equals(bVar.getPUBLIC())) {
                            i = R.string.privacy_preference_level_public;
                        } else if (aVar.equals(bVar.getFOLLOWERS_ONLY())) {
                            i = R.string.privacy_preference_level_followers_only;
                        } else if (aVar.equals(bVar.getONLY_ME())) {
                            i = R.string.privacy_preference_level_private;
                        } else if (aVar.equals(bVar.getOFF())) {
                            i = R.string.privacy_preference_level_no;
                        } else if (aVar.equals(bVar.getON())) {
                            i = R.string.privacy_preference_level_yes;
                        } else {
                            i = aVar.equals(a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                        }
                        return context2.getString(i);
                }
            }
        }, (byte) 0));
        final byte b5 = 4;
        this.k = l3j.E(l3j.J(mglVar, new Function1(this) { // from class: us6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                byte b6 = b5;
                ws6 ws6Var = this.c;
                switch (b6) {
                    case 0:
                        ((gu6) obj).getClass();
                        return Integer.valueOf(Intrinsics.f(ws6Var.d, ListLeaveArguments.DeleteList.b) ? R.string.collab_list_delete_list : R.string.collab_list_leave_list);
                    case 1:
                        gu6 gu6Var = (gu6) obj;
                        gu6Var.getClass();
                        tt6 tt6Var = gu6Var.c;
                        if (tt6Var != null) {
                            if (tt6Var instanceof rt6) {
                                return gu6Var.a;
                            }
                            if (tt6Var instanceof st6) {
                                String string = ws6Var.c.getString(R.string.my_favorites);
                                string.getClass();
                                return string;
                            }
                        }
                        k530.a();
                        return null;
                    case 2:
                        String str = (String) obj;
                        gu6 gu6Var2 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str, gu6Var2 != null ? gu6Var2.a : null)) {
                            du6 du6Var2 = ws6Var.b;
                            str.getClass();
                            du6Var2.getClass();
                            mgl mglVar4 = du6Var2.l;
                            gu6 gu6VarC6 = du6Var2.C6();
                            gu6VarC6.getClass();
                            mglVar4.k(gu6.a(gu6VarC6, str, null, null, null, 0, null, false, null, 1022));
                        }
                        return Unit.a;
                    case 3:
                        String str2 = (String) obj;
                        gu6 gu6Var3 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str2, gu6Var3 != null ? gu6Var3.b : null)) {
                            du6 du6Var3 = ws6Var.b;
                            str2.getClass();
                            du6Var3.getClass();
                            mgl mglVar5 = du6Var3.l;
                            gu6 gu6VarC7 = du6Var3.C6();
                            gu6VarC7.getClass();
                            mglVar5.k(gu6.a(gu6VarC7, null, str2, null, null, 0, null, false, null, 1021));
                        }
                        return Unit.a;
                    default:
                        gu6 gu6Var4 = (gu6) obj;
                        gu6Var4.getClass();
                        Context context2 = ws6Var.c;
                        a aVar = gu6Var4.g;
                        aVar.getClass();
                        a.b bVar = a.Companion;
                        if (aVar.equals(bVar.getPUBLIC())) {
                            i = R.string.privacy_preference_level_public;
                        } else if (aVar.equals(bVar.getFOLLOWERS_ONLY())) {
                            i = R.string.privacy_preference_level_followers_only;
                        } else if (aVar.equals(bVar.getONLY_ME())) {
                            i = R.string.privacy_preference_level_private;
                        } else if (aVar.equals(bVar.getOFF())) {
                            i = R.string.privacy_preference_level_no;
                        } else if (aVar.equals(bVar.getON())) {
                            i = R.string.privacy_preference_level_yes;
                        } else {
                            i = aVar.equals(a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                        }
                        return context2.getString(i);
                }
            }
        }));
        this.l = l3j.J(mglVar, new r36((byte) 26));
        this.m = l3j.J(mglVar, new Function1(this) { // from class: us6
            public final /* synthetic */ ws6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                byte b6 = b;
                ws6 ws6Var = this.c;
                switch (b6) {
                    case 0:
                        ((gu6) obj).getClass();
                        return Integer.valueOf(Intrinsics.f(ws6Var.d, ListLeaveArguments.DeleteList.b) ? R.string.collab_list_delete_list : R.string.collab_list_leave_list);
                    case 1:
                        gu6 gu6Var = (gu6) obj;
                        gu6Var.getClass();
                        tt6 tt6Var = gu6Var.c;
                        if (tt6Var != null) {
                            if (tt6Var instanceof rt6) {
                                return gu6Var.a;
                            }
                            if (tt6Var instanceof st6) {
                                String string = ws6Var.c.getString(R.string.my_favorites);
                                string.getClass();
                                return string;
                            }
                        }
                        k530.a();
                        return null;
                    case 2:
                        String str = (String) obj;
                        gu6 gu6Var2 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str, gu6Var2 != null ? gu6Var2.a : null)) {
                            du6 du6Var2 = ws6Var.b;
                            str.getClass();
                            du6Var2.getClass();
                            mgl mglVar4 = du6Var2.l;
                            gu6 gu6VarC6 = du6Var2.C6();
                            gu6VarC6.getClass();
                            mglVar4.k(gu6.a(gu6VarC6, str, null, null, null, 0, null, false, null, 1022));
                        }
                        return Unit.a;
                    case 3:
                        String str2 = (String) obj;
                        gu6 gu6Var3 = (gu6) ws6Var.a.d();
                        if (!Intrinsics.f(str2, gu6Var3 != null ? gu6Var3.b : null)) {
                            du6 du6Var3 = ws6Var.b;
                            str2.getClass();
                            du6Var3.getClass();
                            mgl mglVar5 = du6Var3.l;
                            gu6 gu6VarC7 = du6Var3.C6();
                            gu6VarC7.getClass();
                            mglVar5.k(gu6.a(gu6VarC7, null, str2, null, null, 0, null, false, null, 1021));
                        }
                        return Unit.a;
                    default:
                        gu6 gu6Var4 = (gu6) obj;
                        gu6Var4.getClass();
                        Context context2 = ws6Var.c;
                        a aVar = gu6Var4.g;
                        aVar.getClass();
                        a.b bVar = a.Companion;
                        if (aVar.equals(bVar.getPUBLIC())) {
                            i = R.string.privacy_preference_level_public;
                        } else if (aVar.equals(bVar.getFOLLOWERS_ONLY())) {
                            i = R.string.privacy_preference_level_followers_only;
                        } else if (aVar.equals(bVar.getONLY_ME())) {
                            i = R.string.privacy_preference_level_private;
                        } else if (aVar.equals(bVar.getOFF())) {
                            i = R.string.privacy_preference_level_no;
                        } else if (aVar.equals(bVar.getON())) {
                            i = R.string.privacy_preference_level_yes;
                        } else {
                            i = aVar.equals(a.d.INSTANCE) ? R.string.privacy_preference_level_unknown : R.string.empty;
                        }
                        return context2.getString(i);
                }
            }
        });
    }
}
