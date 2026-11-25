package com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.result;

import android.content.Intent;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import defpackage.k530;
import defpackage.ut6;
import defpackage.vj;
import defpackage.vt6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends vj {
    @Override // defpackage.vj
    public final Object c(Intent intent, int i) {
        ut6 ut6Var;
        ListLeaveArguments listLeaveArguments;
        ut6[] ut6VarArrValues = ut6.values();
        int length = ut6VarArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                ut6Var = null;
                break;
            }
            ut6Var = ut6VarArrValues[i2];
            if (ut6Var.getCode() == i) {
                break;
            }
            i2++;
        }
        int i3 = ut6Var == null ? -1 : vt6.a[ut6Var.ordinal()];
        if (i3 == -1) {
            return CreateListFragmentResult.NoActionRequired.b;
        }
        if (i3 == 1) {
            return new CreateListFragmentResult.DeleteList(intent != null ? intent.getLongExtra("existing list local id key", 0L) : 0L);
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return CreateListFragmentResult.ShowOwnershipTransfer.b;
            }
            k530.a();
            return null;
        }
        if (intent == null || (listLeaveArguments = (ListLeaveArguments) intent.getParcelableExtra("CreateListActivity.Keys.ListLeaveArguments")) == null) {
            listLeaveArguments = ListLeaveArguments.DeleteList.b;
        }
        return new CreateListFragmentResult.LeaveCollaborativeList(listLeaveArguments);
    }
}
