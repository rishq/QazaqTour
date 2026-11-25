package com.alltrails.alltrails.ui.dialog;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import defpackage.ll4;
import defpackage.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ChoosePhotoTypeDialog extends BaseDialogFragment {
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.s = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fragment_add_photo, viewGroup);
        PackageManager packageManager = getActivity().getPackageManager();
        viewInflate.findViewById(R.id.photo_add_gallery_button).setOnClickListener(new ll4(this, (byte) 0));
        View viewFindViewById = viewInflate.findViewById(R.id.photo_add_camera_button);
        if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(packageManager) != null) {
            viewFindViewById.setOnClickListener(new ll4(this, (byte) 1));
            return viewInflate;
        }
        viewFindViewById.setVisibility(8);
        y.e("ChoosePhotoTypeDialog", "No activity found to handle taking a picture");
        return viewInflate;
    }
}
