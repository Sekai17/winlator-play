#!/system/bin/sh
# ruta real del prefix en tu teléfono
PREFIX=/sdcard/Android/data/com.winlator/files/imagefs

export WINEPREFIX=$PREFIX/home/.wine
export BOX64_DYNAREC_BIGBLOCK=1

# 1. cursor invisible
cp $PREFIX/usr/share/icons/blank.cur $WINEPREFIX/drive_c/windows/Cursors/arrow.cur

# 2. arranca directo al.exe, sin explorer
wine start /unix /sdcard/Games/TU_JUEGO.exe -fullscreen
