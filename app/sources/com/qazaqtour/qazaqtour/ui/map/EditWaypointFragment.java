package com.qazaqtour.qazaqtour.ui.map;

import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.map.EditWaypointFragment;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.c88;
import defpackage.dwd;
import defpackage.hm2;
import defpackage.n5k;
import defpackage.osx;
import defpackage.pcz;
import defpackage.pz9;
import defpackage.r01;
import defpackage.rz1;
import defpackage.sfk;
import defpackage.v78;
import defpackage.zq20;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class EditWaypointFragment extends BaseFragment {
    public long f;
    public long g;
    public zq20 h;
    public double i;
    public double j;
    public dwd k;
    public pcz l;
    public sfk m;
    public pz9 n;
    public hm2 o;

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = getArguments().getLong("KEY_MAP_LOCAL_ID");
        this.g = getArguments().getLong("KEY_WAYPOINT_LOCAL_ID", 0L);
        this.i = getArguments().getDouble("KEY_LATITUDE");
        this.j = getArguments().getDouble("KEY_LONGITUDE");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        zq20 zq20VarR;
        dwd dwdVarB = dwd.b(layoutInflater, viewGroup);
        this.k = dwdVarB;
        final byte b = 0;
        dwdVarB.c.setOnClickListener(new View.OnClickListener(this) { // from class: oz9
            public final /* synthetic */ EditWaypointFragment c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                EditWaypointFragment editWaypointFragment = this.c;
                switch (b2) {
                    case 0:
                        zq20 zq20Var = editWaypointFragment.h;
                        if (zq20Var != null) {
                            if (zq20Var.getRemoteId() != 0) {
                                editWaypointFragment.h.setMarkedForDeletion(true);
                                ((v78) editWaypointFragment.n).L(editWaypointFragment.h);
                            } else {
                                ((v78) editWaypointFragment.n).j(editWaypointFragment.h);
                                editWaypointFragment.l.y();
                            }
                            editWaypointFragment.getActivity().finish();
                        }
                        break;
                    default:
                        boolean zIsEmpty = TextUtils.isEmpty(editWaypointFragment.k.e.getText().toString().trim());
                        dwd dwdVar = editWaypointFragment.k;
                        if (zIsEmpty) {
                            TextInputLayout textInputLayout = dwdVar.f;
                            String string = editWaypointFragment.getString(R.string.input_required_waypoint_name);
                            string.getClass();
                            c8j.g0(textInputLayout, string);
                        } else {
                            try {
                                String string2 = dwdVar.e.getText().toString();
                                String string3 = editWaypointFragment.k.d.getText().toString();
                                Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
                                locale.getClass();
                                String languageTag = locale.toLanguageTag();
                                if (editWaypointFragment.h == null) {
                                    zq20 zq20Var2 = new zq20(string2, languageTag, string3, languageTag);
                                    editWaypointFragment.h = zq20Var2;
                                    zq20Var2.setMapLocalId(editWaypointFragment.f);
                                }
                                editWaypointFragment.h.setName(string2);
                                editWaypointFragment.h.setDescription(string3);
                                k8j location = editWaypointFragment.h.getLocation();
                                if (location == null) {
                                    location = new k8j();
                                    editWaypointFragment.h.setLocation(location);
                                }
                                location.setLat(editWaypointFragment.i);
                                location.setLng(editWaypointFragment.j);
                                if (editWaypointFragment.h.getWaypointDisplayProperty() == null) {
                                    editWaypointFragment.h.setWaypointDisplayProperty(new ir20());
                                }
                                if (editWaypointFragment.h.getRemoteId() != 0) {
                                    editWaypointFragment.h.setMarkedForSync(true);
                                }
                                ((v78) editWaypointFragment.n).L(editWaypointFragment.h);
                                editWaypointFragment.l.y();
                                editWaypointFragment.m.k0(editWaypointFragment.h.getMapLocalId(), editWaypointFragment.o.k.n());
                                editWaypointFragment.getActivity().setResult(-1);
                                editWaypointFragment.getActivity().finish();
                            } catch (Exception e) {
                                y.b("EditWaypointFragment", "Error saving waypoint", e);
                            }
                        }
                        break;
                }
            }
        });
        if (this.g != 0) {
            this.k.b.setVisibility(0);
            this.k.c.setEnabled(false);
        }
        this.k.e.requestFocus();
        long j = this.g;
        if (j != 0) {
            v78 v78Var = (v78) this.n;
            rz1 rz1Var = v78Var.u;
            rz1Var.getClass();
            osx osxVar = new osx("map_markers");
            osxVar.b = rz1.i;
            String[] strArr = {String.valueOf(j)};
            osxVar.c = "_id = ?";
            osxVar.d = strArr;
            osxVar.e = "sort_order ASC, remote_id ASC, _id ASC";
            osxVar.b("1");
            Cursor cursorO = rz1Var.b.o(osxVar.a());
            n5k n5kVarF = cursorO.moveToFirst() ? rz1.f(cursorO) : null;
            if (!cursorO.isClosed()) {
                cursorO.close();
            }
            if (n5kVarF == null || !zq20.MAP_MARKER_TYPE.equals(n5kVarF.e)) {
                zq20VarR = null;
            } else {
                zq20VarR = c88.r(n5kVarF);
                if (zq20VarR != null) {
                    zq20VarR.setLocation(c88.d(v78Var.k.o(n5kVarF.f)));
                }
            }
            this.h = zq20VarR;
        }
        final byte b2 = 1;
        this.k.h.setOnClickListener(new View.OnClickListener(this) { // from class: oz9
            public final /* synthetic */ EditWaypointFragment c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                EditWaypointFragment editWaypointFragment = this.c;
                switch (b3) {
                    case 0:
                        zq20 zq20Var = editWaypointFragment.h;
                        if (zq20Var != null) {
                            if (zq20Var.getRemoteId() != 0) {
                                editWaypointFragment.h.setMarkedForDeletion(true);
                                ((v78) editWaypointFragment.n).L(editWaypointFragment.h);
                            } else {
                                ((v78) editWaypointFragment.n).j(editWaypointFragment.h);
                                editWaypointFragment.l.y();
                            }
                            editWaypointFragment.getActivity().finish();
                        }
                        break;
                    default:
                        boolean zIsEmpty = TextUtils.isEmpty(editWaypointFragment.k.e.getText().toString().trim());
                        dwd dwdVar = editWaypointFragment.k;
                        if (zIsEmpty) {
                            TextInputLayout textInputLayout = dwdVar.f;
                            String string = editWaypointFragment.getString(R.string.input_required_waypoint_name);
                            string.getClass();
                            c8j.g0(textInputLayout, string);
                        } else {
                            try {
                                String string2 = dwdVar.e.getText().toString();
                                String string3 = editWaypointFragment.k.d.getText().toString();
                                Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
                                locale.getClass();
                                String languageTag = locale.toLanguageTag();
                                if (editWaypointFragment.h == null) {
                                    zq20 zq20Var2 = new zq20(string2, languageTag, string3, languageTag);
                                    editWaypointFragment.h = zq20Var2;
                                    zq20Var2.setMapLocalId(editWaypointFragment.f);
                                }
                                editWaypointFragment.h.setName(string2);
                                editWaypointFragment.h.setDescription(string3);
                                k8j location = editWaypointFragment.h.getLocation();
                                if (location == null) {
                                    location = new k8j();
                                    editWaypointFragment.h.setLocation(location);
                                }
                                location.setLat(editWaypointFragment.i);
                                location.setLng(editWaypointFragment.j);
                                if (editWaypointFragment.h.getWaypointDisplayProperty() == null) {
                                    editWaypointFragment.h.setWaypointDisplayProperty(new ir20());
                                }
                                if (editWaypointFragment.h.getRemoteId() != 0) {
                                    editWaypointFragment.h.setMarkedForSync(true);
                                }
                                ((v78) editWaypointFragment.n).L(editWaypointFragment.h);
                                editWaypointFragment.l.y();
                                editWaypointFragment.m.k0(editWaypointFragment.h.getMapLocalId(), editWaypointFragment.o.k.n());
                                editWaypointFragment.getActivity().setResult(-1);
                                editWaypointFragment.getActivity().finish();
                            } catch (Exception e) {
                                y.b("EditWaypointFragment", "Error saving waypoint", e);
                            }
                        }
                        break;
                }
            }
        });
        zq20 zq20Var = this.h;
        if (zq20Var == null) {
            this.k.e.setText((CharSequence) null);
            this.k.d.setText((CharSequence) null);
            this.k.b.setVisibility(8);
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(zq20Var.getNameOriginal());
            dwd dwdVar = this.k;
            if (zIsEmpty) {
                dwdVar.e.setText(this.h.getName());
            } else {
                dwdVar.e.setText(this.h.getNameOriginal());
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(this.h.getDescriptionOriginal());
            dwd dwdVar2 = this.k;
            if (zIsEmpty2) {
                dwdVar2.d.setText(this.h.getDescription());
            } else {
                dwdVar2.d.setText(this.h.getDescriptionOriginal());
            }
            this.k.b.setVisibility(0);
            this.k.c.setEnabled(true);
        }
        return this.k.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        r01.e(this.g == 0 ? "Add Waypoint" : "Edit Waypoint", getActivity());
    }
}
