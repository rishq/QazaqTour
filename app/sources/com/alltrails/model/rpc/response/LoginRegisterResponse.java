package com.alltrails.model.rpc.response;

import com.alltrails.model.rpc.Meta;
import defpackage.ixp;
import defpackage.wq10;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class LoginRegisterResponse extends BaseResponse {
    private final Boolean is_referral_completion;
    private final ixp permissions;
    private final wq10 user;

    public LoginRegisterResponse(Meta meta, ixp ixpVar, wq10 wq10Var, Boolean bool) {
        super(meta);
        this.permissions = ixpVar;
        this.user = wq10Var;
        this.is_referral_completion = bool;
    }

    public Boolean getIsReferralCompletion() {
        return this.is_referral_completion;
    }

    public ixp getPermissions() {
        return this.permissions;
    }

    public wq10 getUser() {
        return this.user;
    }

    public String toString() {
        return "LoginRegisterResponse [permissions=" + this.permissions + ", user=" + this.user + ", is_referral_completion=" + this.is_referral_completion + "]";
    }
}
