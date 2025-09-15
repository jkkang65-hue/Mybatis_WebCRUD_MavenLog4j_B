function writeSave() {
	var writeform = document.writeform;

	if (!writeform.name.value) {
		alert("이름을 입력하세요.");
		writeform.name.focus();
		
		return false;
	}
	
	if (!writeform.age.value) {
		alert("나이를 입력하세요.");
		
		writeform.age.focus();
		return false;
	} else	if (writeform.age.value > 100) {
		alert("나이는 100보다 클수 없습니다.");
		
		writeform.age.focus();
		return false;
	}	
};