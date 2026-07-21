document.addEventListener('DOMContentLoaded', function () {
    const display = document.getElementById('display');
    const buttons = document.querySelectorAll('.btn');

    let currentInput = '';
    let firstValue = null;
    let operator = null;

    buttons.forEach(button => {
        button.addEventListener('click', function () {
            const value = button.dataset.value;

            if (/\d/.test(value) || value === '.') {
                currentInput += value;
                display.value = currentInput;
            } else if (value === 'C') {
                currentInput = '';
                firstValue = null;
                operator = null;
                display.value = '';
            } else if (value === '=') {
                if (firstValue !== null && operator && currentInput !== '') {
                    const secondValue = parseFloat(currentInput);
                    let result;

                    switch (operator) {
                        case '+': result = firstValue + secondValue; break;
                        case '-': result = firstValue - secondValue; break;
                        case '*': result = firstValue * secondValue; break;
                        case '/': result = secondValue === 0 ? 'Error' : firstValue / secondValue; break;
                        default: result = 'Error';
                    }

                    display.value = result;
                    currentInput = String(result);
                    firstValue = null;
                    operator = null;
                }
            } else {
                if (currentInput !== '') {
                    if (firstValue === null) {
                        firstValue = parseFloat(currentInput);
                    } else if (operator) {
                        const secondValue = parseFloat(currentInput);
                        let result;

                        switch (operator) {
                            case '+': result = firstValue + secondValue; break;
                            case '-': result = firstValue - secondValue; break;
                            case '*': result = firstValue * secondValue; break;
                            case '/': result = secondValue === 0 ? 'Error' : firstValue / secondValue; break;
                            default: result = 'Error';
                        }

                        firstValue = result;
                        display.value = result;
                    }

                    operator = value;
                    currentInput = '';
                }
            }
        });
    });
});
