package com.die2ff.usbcam.update;

/** Immutable snapshot of what the updater is doing, for the dialog and the About screen. */
public final class UpdateState {

    public enum Kind {
        IDLE,
        CHECKING,
        UP_TO_DATE,
        AVAILABLE,
        DOWNLOADING,
        NEEDS_INSTALL_PERMISSION,
        INSTALLING,
        FAILED
    }

    public final Kind kind;
    /** Release being offered / downloaded / installed; null for the plain statuses. */
    public final ReleaseParser.UpdateInfo info;
    /** 0..1 while downloading, or -1 when the size is unknown. */
    public final float progress;
    /** Human-readable failure reason, already localised. */
    public final String message;
    /** Whether the dialog should be on screen. */
    public final boolean dialogVisible;

    private UpdateState(Kind kind, ReleaseParser.UpdateInfo info, float progress,
                        String message, boolean dialogVisible) {
        this.kind = kind;
        this.info = info;
        this.progress = progress;
        this.message = message;
        this.dialogVisible = dialogVisible;
    }

    static UpdateState idle() {
        return new UpdateState(Kind.IDLE, null, 0f, null, false);
    }

    static UpdateState checking() {
        return new UpdateState(Kind.CHECKING, null, 0f, null, false);
    }

    static UpdateState upToDate() {
        return new UpdateState(Kind.UP_TO_DATE, null, 0f, null, false);
    }

    static UpdateState available(ReleaseParser.UpdateInfo info, boolean showDialog) {
        return new UpdateState(Kind.AVAILABLE, info, 0f, null, showDialog);
    }

    static UpdateState downloading(ReleaseParser.UpdateInfo info, float progress) {
        return new UpdateState(Kind.DOWNLOADING, info, progress, null, true);
    }

    static UpdateState needsInstallPermission(ReleaseParser.UpdateInfo info) {
        return new UpdateState(Kind.NEEDS_INSTALL_PERMISSION, info, 0f, null, true);
    }

    static UpdateState installing(ReleaseParser.UpdateInfo info) {
        return new UpdateState(Kind.INSTALLING, info, 0f, null, true);
    }

    static UpdateState failed(String message) {
        return failed(message, null);
    }

    static UpdateState failed(String message, ReleaseParser.UpdateInfo info) {
        return new UpdateState(Kind.FAILED, info, 0f, message, true);
    }

    UpdateState dismissed() {
        return new UpdateState(kind, info, progress, message, false);
    }

    UpdateState withDialog(boolean visible) {
        return new UpdateState(kind, info, progress, message, visible);
    }

    public boolean isBusy() {
        return kind == Kind.DOWNLOADING || kind == Kind.INSTALLING;
    }
}
