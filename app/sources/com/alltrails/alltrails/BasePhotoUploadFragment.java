package com.alltrails.alltrails;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.ddw;
import defpackage.gow;
import defpackage.hk;
import defpackage.m00;
import defpackage.ml4;
import defpackage.p0n;
import defpackage.p9q;
import defpackage.pnk;
import defpackage.u;
import defpackage.uvp;
import defpackage.w1;
import defpackage.w7;
import defpackage.wj;
import defpackage.xp30;
import defpackage.y;
import defpackage.yj;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class BasePhotoUploadFragment extends BaseFragment implements ml4 {
    public static String k;
    public final yj f = registerForActivityResult(new wj((byte) 1), new hk(this, 1));
    public long g;
    public long h;
    public long i;
    public xp30 j;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class CannotFindFileDialogFragment extends DialogFragment {
        public static CannotFindFileDialogFragment c0(BasePhotoUploadFragment basePhotoUploadFragment) {
            CannotFindFileDialogFragment cannotFindFileDialogFragment = new CannotFindFileDialogFragment();
            cannotFindFileDialogFragment.setTargetFragment(basePhotoUploadFragment, 0);
            return cannotFindFileDialogFragment;
        }

        @Override // androidx.fragment.app.DialogFragment
        public final Dialog X(Bundle bundle) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setMessage(getString(R.string.message_photo_upload_file_not_found_browse_files)).setPositiveButton(R.string.button_browse, new a(this)).setNegativeButton(R.string.button_cancel, (DialogInterface.OnClickListener) null);
            return builder.create();
        }
    }

    public static String a0(long j, long j2, String str) {
        StringBuilder sbT = u.t(j, "atphoto_gallery_", str, "_");
        sbT.append("_");
        sbT.append(j2);
        return sbT.toString();
    }

    public abstract ddw b0(File file, Location location);

    public abstract void c0(Uri uri);

    public final void d0() {
        Context contextRequireContext = requireContext();
        uvp uvpVar = uvp.CAMERA;
        File fileF = null;
        if (contextRequireContext.checkSelfPermission(uvpVar.getPermissionString()) != 0) {
            if (shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                p0n.k(requireContext());
                return;
            } else {
                this.f.a(uvpVar.getPermissionString(), null);
                return;
            }
        }
        PackageManager packageManager = getActivity().getPackageManager();
        try {
            fileF = w7.f("atphoto_camera_tempfile", getActivity());
        } catch (IOException e) {
            y.b("BasePhotoUploadFragment", "Error creating file on external storage", e);
        }
        if (isDetached()) {
            return;
        }
        if (fileF == null) {
            gow.n(P(), R.string.message_photo_upload_file_creation_failed, 0).k();
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        y.a("BasePhotoUploadFragment", "BasePhotoUploadFragment setting lastCameraImageFilePath:" + fileF.getAbsolutePath());
        k = fileF.getAbsolutePath();
        Uri uriC = FileProvider.c(getContext(), "com.alltrails.alltrails.provider", fileF);
        intent.putExtra("output", uriC);
        intent.addFlags(1);
        intent.addFlags(2);
        Iterator<ResolveInfo> it = getContext().getPackageManager().queryIntentActivities(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM).iterator();
        while (it.hasNext()) {
            getContext().grantUriPermission(it.next().activityInfo.packageName, uriC, 3);
        }
        if (packageManager.queryIntentActivities(intent, 64).size() > 1) {
            intent = Intent.createChooser(intent, "Take photo");
        }
        startActivityForResult(intent, 998);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        View viewP;
        y.a("BasePhotoUploadFragment", "BasePhotoUploadFragment onActivityResult parentRemoteId: " + this.g + "parentLocalId: " + this.h + " requestCode: " + i);
        p9q.G(this, i, i2, intent, new w1(this, (byte) 22));
        if (i != 998) {
            if (i != 999) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            if (i2 == -1) {
                y.a("BasePhotoUploadFragment", "BasePhotoUploadFragment gallery image selected");
                Uri data = intent.getData();
                try {
                    getActivity().getContentResolver().takePersistableUriPermission(data, intent.getFlags() & 1);
                } catch (SecurityException e) {
                    y.b("BasePhotoUploadFragment", "Security exception accessing gallery", e);
                }
                c0(data);
                return;
            }
            return;
        }
        if (i2 != -1) {
            if (i2 == 0 && (viewP = P()) != null) {
                gow.n(viewP, R.string.message_cannot_save_photo, -1).k();
                return;
            }
            return;
        }
        y.a("BasePhotoUploadFragment", "BasePhotoUploadFragment processCameraPhoto lastCameraImageFilePath:" + k);
        if (k == null) {
            y.b("BasePhotoUploadFragment", "Cannot process camera photo, last file path null", new RuntimeException("Cannot process camera photo, last file path null"));
            CannotFindFileDialogFragment cannotFindFileDialogFragmentC0 = (CannotFindFileDialogFragment) getFragmentManager().F("CannotFindFileDialogFragment");
            if (cannotFindFileDialogFragmentC0 == null) {
                cannotFindFileDialogFragmentC0 = CannotFindFileDialogFragment.c0(this);
            }
            if (cannotFindFileDialogFragmentC0.isAdded()) {
                return;
            }
            cannotFindFileDialogFragmentC0.b0(getFragmentManager(), "CannotFindFileDialogFragment");
            return;
        }
        File file = new File(k);
        if (file.exists() && file.canRead()) {
            k = null;
            b0(file, this.j.z()).h(new m00(this, (byte) 4), new pnk("BasePhotoUploadFragment", "Error processing camera photo", (byte) 1));
        } else {
            gow.n(P(), R.string.message_photo_upload_file_creation_failed, 0).k();
            String string = getString(R.string.message_photo_upload_file_creation_failed);
            string.getClass();
            y.c("BasePhotoUploadFragment", string, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.g = bundle.getLong("KEY_PARENT_REMOTE_ID");
            this.h = bundle.getLong("KEY_PARENT_LOCAL_ID");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        long j = this.g;
        if (j > 0) {
            bundle.putLong("KEY_PARENT_REMOTE_ID", j);
        }
        long j2 = this.h;
        if (j2 > 0) {
            bundle.putLong("KEY_PARENT_LOCAL_ID", j2);
        }
    }
}
