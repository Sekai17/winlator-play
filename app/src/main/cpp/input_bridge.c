#include <linux/uinput.h>
#include <fcntl.h>

int fd = open("/dev/uinput", O_WRONLY);
void sendButton(int code, int val){
    struct input_event ev = {0};
    ev.type = EV_KEY; ev.code = BTN_A + code; ev.value = val;
    write(fd, &ev, sizeof(ev));
}
