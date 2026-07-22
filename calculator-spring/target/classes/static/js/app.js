document.addEventListener('DOMContentLoaded', function () {
    const display = document.getElementById('display');
    const buttons = document.querySelectorAll('.btn');

    let expression = '';

    function updateDisplay() {
        display.value = expression;
    }

    function calculateExpression() {
        const match = expression.match(/(-?\d+(?:\.\d+)?)\s*([+\-*/])\s*(-?\d+(?:\.\d+)?)/);

        if (!match) {
            return 'Error';
        }

        const firstNumber = parseFloat(match[1]);
        const operator = match[2];
        const secondNumber = parseFloat(match[3]);

        switch (operator) {
            case '+': return firstNumber + secondNumber;
            case '-': return firstNumber - secondNumber;
            case '*': return firstNumber * secondNumber;
            case '/':
                if (secondNumber === 0) {
                    return 'Error';
                }
                return firstNumber / secondNumber;
            default:
                return 'Error';
        }
    }

    buttons.forEach(button => {
        button.addEventListener('click', function () {
            const value = button.dataset.value;

            if (/\d/.test(value) || value === '.') {
                expression += value;
                updateDisplay();
            } else if (value === 'C') {
                expression = '';
                updateDisplay();
            } else if (value === '=') {
                const result = calculateExpression();
                expression = String(result);
                updateDisplay();
            } else {
                if (!expression) {
                    return;
                }

                if (/[+\-*/]$/.test(expression)) {
                    expression = expression.slice(0, -1) + value;
                } else {
                    expression += ' ' + value + ' ';
                }

                updateDisplay();
            }
        });
    });
});
