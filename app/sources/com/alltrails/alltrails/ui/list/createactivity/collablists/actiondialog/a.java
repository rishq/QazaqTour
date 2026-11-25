package com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog;

import defpackage.k530;
import defpackage.me0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final me0 a(CollabListActionModalDialogConfig collabListActionModalDialogConfig) {
        collabListActionModalDialogConfig.getClass();
        if (collabListActionModalDialogConfig != null) {
            if (collabListActionModalDialogConfig instanceof CollabListActionModalDialogConfig.Delete) {
                return me0.DeleteList;
            }
            if ((collabListActionModalDialogConfig instanceof CollabListActionModalDialogConfig.LeaveAsCollaborator) || (collabListActionModalDialogConfig instanceof CollabListActionModalDialogConfig.TransferOwnershipInstantly)) {
                return me0.LeaveList;
            }
        }
        k530.a();
        return null;
    }
}
