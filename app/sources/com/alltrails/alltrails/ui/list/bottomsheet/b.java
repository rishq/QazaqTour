package com.alltrails.alltrails.ui.list.bottomsheet;

import android.os.Bundle;
import defpackage.v4e;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b extends v4e implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo parceledListInfo = (ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo) obj;
        parceledListInfo.getClass();
        ((a) this.receiver).getClass();
        ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog = new ListItemIncompatiblePrivacyLevelDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ListItemIncompatiblePrivacyLevelDialogFragment.ArgKeys.ListInfo", parceledListInfo);
        listItemIncompatiblePrivacyLevelDialog.setArguments(bundle);
        return listItemIncompatiblePrivacyLevelDialog;
    }
}
