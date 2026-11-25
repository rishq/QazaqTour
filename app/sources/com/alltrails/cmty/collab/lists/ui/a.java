package com.alltrails.cmty.collab.lists.ui;

import defpackage.hm2;
import defpackage.hw4;
import defpackage.qx4;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final hm2 a;
    public final qx4 b;

    public a(hm2 hm2Var, qx4 qx4Var) {
        hm2Var.getClass();
        qx4Var.getClass();
        this.a = hm2Var;
        this.b = qx4Var;
    }

    public final ListLeaveArguments a(long j) {
        qx4 qx4Var = this.b;
        boolean z = qx4Var.f().size() <= 1;
        hm2 hm2Var = this.a;
        boolean z2 = hm2Var.k.p() == j;
        ArrayList arrayListF = qx4Var.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListF) {
            if (((hw4) obj).a.a != hm2Var.k.p()) {
                arrayList.add(obj);
            }
        }
        if (z) {
            return ListLeaveArguments.DeleteList.b;
        }
        if (z2 && arrayList.size() == 1) {
            return new ListLeaveArguments.LeaveAsOwnerWithInstantTransfer(((hw4) CollectionsKt.U(arrayList)).a.a);
        }
        return z2 ? ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b : ListLeaveArguments.LeaveListAsCollaborator.b;
    }
}
