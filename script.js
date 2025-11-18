// 페이지가 로드되면 실행
document.addEventListener('DOMContentLoaded', function() {
    const button = document.getElementById('myButton');

    button.addEventListener('click', function() {
        alert('안녕하세요! 버튼을 클릭하셨습니다.');

        // 버튼 텍스트 변경
        if (button.textContent === '클릭해보세요') {
            button.textContent = '다시 클릭!';
        } else {
            button.textContent = '클릭해보세요';
        }
    });

    console.log('스크립트가 정상적으로 로드되었습니다!');
});