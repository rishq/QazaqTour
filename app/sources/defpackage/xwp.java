package defpackage;

import com.qazaqtour.infra.permissions.android.PermissionPrePromptDialog;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xwp {
    public static PermissionPrePromptDialog a(uyr uyrVar) {
        PermissionPrePromptDialog permissionPrePromptDialog = new PermissionPrePromptDialog();
        permissionPrePromptDialog.setArguments(ut3.X(new Pair("PermissionPrePromptDialog.ArgKeys.Title", Integer.valueOf(uyrVar.a)), new Pair("PermissionPrePromptDialog.ArgKeys.Description", Integer.valueOf(uyrVar.b)), new Pair("PermissionPrePromptDialog.ArgKeys.PrimaryButtonText", Integer.valueOf(uyrVar.d)), new Pair("PermissionPrePromptDialog.ArgKeys.SecondaryButtonText", Integer.valueOf(uyrVar.e)), new Pair("PermissionPrePromptDialog.ArgKeys.Icon", Integer.valueOf(uyrVar.c))));
        return permissionPrePromptDialog;
    }
}
